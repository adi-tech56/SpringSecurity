package com.example.SpringSecure.service;

import com.example.SpringSecure.Repo.UserRepo;
import com.example.SpringSecure.model.Users;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.net.*;
import java.util.Enumeration;

@Service
public class UserService {
    @Autowired
    private UserRepo repo;
    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);

    public Users saveUser(Users user) {
        //Bcrypt encodded
        user.setPassword(encoder.encode(user.getPassword()));
        return repo.save(user);
    }
    public String Ip (){
        String ip = null;
        try(final DatagramSocket socket = new DatagramSocket()){
            socket.connect(InetAddress.getByName("8.8.8.8"), 10002);
            ip = socket.getLocalAddress().getHostAddress();
//            System.out.println(ip);
        } catch (UnknownHostException | SocketException e) {
            throw new RuntimeException(e);
        }
        return ip;
    }


        public String Mac() {
        String Mac = null;
            try {
                Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
                while (networkInterfaces.hasMoreElements()) {
                    NetworkInterface ni = networkInterfaces.nextElement();
                    byte[] mac = ni.getHardwareAddress();

                    if (mac != null) {
                        StringBuilder sb = new StringBuilder();
                        for (int i = 0; i < mac.length; i++) {
                            sb.append(String.format("%02X%s", mac[i], (i < mac.length - 1) ? "-" : ""));
                        }
                        Mac =  sb.toString();
                        System.out.println("Interface: " + ni.getName() + " - MAC Address: " + sb.toString());
                    }
                }
            } catch (SocketException e) {
                e.printStackTrace();
            }
            return  Mac;
        }
    }

