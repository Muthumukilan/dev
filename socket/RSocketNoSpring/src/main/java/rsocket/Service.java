package rsocket;

import io.rsocket.core.RSocketServer;
import io.rsocket.transport.netty.server.CloseableChannel;
import io.rsocket.transport.netty.server.TcpServerTransport;
import rsocket.service.SocketAccepImpl;

public class Service {
    public static void main(String[] args) {
        RSocketServer socketServer = RSocketServer.create(new SocketAccepImpl());
        CloseableChannel closeableChannel = socketServer.bindNow(TcpServerTransport.create("localhost",6565));

        //keep listening
        closeableChannel.onClose().block();
    }
}
