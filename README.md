# UDPServer

`UDPServer` is a small Java 21 UDP server: it listens on port `9987`, prints the
first datagram it receives, replies with a fixed confirmation message, then
closes and exits. It is the server half of a paired exercise with
[UDPClient](../UDPClient/), which sends `Bom dia` to `127.0.0.1:9987` and waits
for this reply. One exchange per run.

## Prerequisites

- Docker with the Compose plugin
- No Maven, Gradle, or dependencies to install

## Install

Nothing to download beyond the sources:

```bash
git clone [REPO_URL] updHandshake
cd updHandshake/UDPServer
```

## Run with Docker

A real multi-stage image is included (`Dockerfile` + `compose.yml`):

```bash
cd UDPServer
docker compose up -d --build
docker compose logs -f app
```

Then send one datagram and inspect the result:

```bash
printf 'Bom dia' | nc -u -w 1 127.0.0.1 9987
docker compose logs app
```

The container exits after answering — expected. To publish a different host port
(the container port stays `9987`):

```bash
UDP_PORT=5555 docker compose up -d --build
printf 'Bom dia' | nc -u -w 1 127.0.0.1 5555
```

`UDP_PORT` is read from the environment or an optional `.env`. Clean up with
`docker compose down`.

## Endpoints

| Direction | Port | Payload |
|---|---|---|
| Client → server | `9987/udp` | Any text up to 1024 bytes, not parsed |
| Server → client | sender's ephemeral port | `Mensagem recebida, tenha um otimo dia` |

The reply goes to the address and port of the packet just received, so the
sender must keep its socket open while waiting.

## Architecture

Java 21, standard library only.

```text
src/               sources, compiled on demand or by the image
Dockerfile         multi-stage JDK build, JRE runtime
compose.yml        maps ${UDP_PORT:-9987} to container 9987/udp
```

The entry point runs the socket class, which binds UDP `9987`, blocks for one
datagram, echoes it to stdout, replies to the sender and exits. Compose builds
the jar and republishes the port on the host.
