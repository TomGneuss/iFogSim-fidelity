package de.tg_19.research.provisioners;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.util.Arrays;
import java.util.Objects;

public class RamProvisionerDynamicBubble extends RamProvisionerBubble implements HttpHandler {

    /**
     * Creates the RamProvisionerDynamicBubble.
     * Simulates a portion of blocked RAM.
     * Provides an HTTP interface through which the portion of blocked RAM can be updated from outside the simulation.
     *
     * @param ram The total ram capacity from the host that the provisioner can allocate to VMs.
     * @pre ram>=0
     * @post $none
     */
    public RamProvisionerDynamicBubble(int ram, int port) throws IOException {
        super(ram);

        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
        server.createContext("/set-blocked-ram", this);
        server.start();
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        if (Objects.equals(exchange.getRequestMethod(), "POST")) {
            try {
                String data = Arrays.toString(exchange.getRequestBody().readAllBytes());
                JSONObject json = (JSONObject) new JSONParser().parse(data);
                Integer newBlockedRam = (Integer) json.getOrDefault("blockedRam", this.blockedRam);
                setBlockedRam(newBlockedRam);

                String resp = "Accepted new blocked RAM " + newBlockedRam;
                OutputStream os = exchange.getResponseBody();
                os.write(resp.getBytes());
                os.close();
            } catch (ParseException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
