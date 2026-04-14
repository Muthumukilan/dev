package rsocket.service;

import io.rsocket.ConnectionSetupPayload;
import io.rsocket.RSocket;
import io.rsocket.SocketAcceptor;
import reactor.core.publisher.Mono;

public class SocketAccepImpl implements SocketAcceptor {
    @Override
    public Mono<RSocket> accept(ConnectionSetupPayload connectionSetupPayload, RSocket rSocket) {
        String user = connectionSetupPayload.getDataUtf8();
        if (validate(user))
            return Mono.fromCallable(MathService::new);
        return Mono.fromCallable(MathServiceRestrict::new);
    }

    public boolean validate(String user){
        if (user.equals("Muthu"))
            return true;
        return false;
    }
}
