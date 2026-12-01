package our.task.JettyWebSocket;

import java.lang.reflect.Field;

import org.eclipse.jetty.server.Connector;
import org.eclipse.jetty.server.LocalConnector;
import org.eclipse.jetty.server.Server;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertTrue;

public class JettyStarterTest {
    private Server server;
    private LocalConnector connector;
    private Field dataLoaded;
    private boolean previousDataLoaded;

    @Before
    public void startServer() throws Exception {
        dataLoaded = RunProgram.class.getDeclaredField("isDataLoaded");
        dataLoaded.setAccessible(true);
        previousDataLoaded = dataLoaded.getBoolean(null);
        dataLoaded.setBoolean(null, true);
        server = JettyStarter.createServer(0);
        connector = new LocalConnector(server);
        server.setConnectors(new Connector[]{connector});
        server.start();
    }

    @After
    public void stopServer() throws Exception {
        try {
            if (server != null) {
                server.stop();
            }
        } finally {
            dataLoaded.setBoolean(null, previousDataLoaded);
        }
    }

    @Test
    public void servesFaviconThroughTheServletHandler() throws Exception {
        String response = connector.getResponse(
                "GET /favicon.ico HTTP/1.1\r\nHost: localhost\r\nConnection: close\r\n\r\n");

        assertTrue(response, response.startsWith("HTTP/1.1 200 "));
        assertTrue(response, response.contains("text/html;charset=utf-8"));
    }

    @Test
    public void rejectsConflictingHostHeaders() throws Exception {
        String response = connector.getResponse(
                "GET /favicon.ico HTTP/1.1\r\nHost: localhost\r\nHost: other.example\r\n"
                        + "Connection: close\r\n\r\n");

        assertTrue(response, response.startsWith("HTTP/1.1 400 "));
    }
}
