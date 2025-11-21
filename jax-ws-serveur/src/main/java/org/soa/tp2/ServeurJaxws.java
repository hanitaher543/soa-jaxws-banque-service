package org.soa.tp2;
import jakarta.xml.ws.Endpoint;




public class ServeurJaxws
{
    public static void main(String[] args)
    {
        String adresseIp="192.168.56.1";
        String url ="http://"+adresseIp+":8585/";
// publier le service web
        Endpoint.publish(url, new BanqueService());
        System.out.println(url);
    }
}