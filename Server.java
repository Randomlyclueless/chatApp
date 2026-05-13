import java.net.*;
class Server{
    
    ServerSocket server;
    // the servercocketserver opens port and waits for clients to connect to it. when a client connects to the server, the server creates a new socket for that client and the server can communicate with the client through that socket
    Socket socket;
    // actual communication after connection is done through socket. the server can read and write data to the client through the socket

    public Server(){
        try{
            server = new ServerSocket(7777);
            System.out.println("Server is ready to accept connection");
            System.out.println("waiting ....");
            socket = server.accept();
            
        }catch(Exception e){
            e.printStackTrace();
        }
        
    }
    
    
    
    public static void main(String[] args)
    {
    System.out.println("This is server. starting the server");
    new Server();
    }
}