package com.fiap.futurotrabalho.config;

import com.fiap.futurotrabalho.domain.Track;
import com.fiap.futurotrabalho.domain.User;
import com.fiap.futurotrabalho.repositories.TrackRepository;
import com.fiap.futurotrabalho.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.util.ArrayList;
import java.util.List;

@Configuration
@Profile("local")
public class LocalConfig {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TrackRepository trackRepository;

    @Bean
    public CommandLineRunner startDB() {
        return args -> {
            User u1 = new User(null, "Luiz", "felipe@gmail.com");
            User u2 = new User(null, "Maria", "maria@gmail.com");
            User u3 = new User(null, "Joao", "joao@gmail.com");
            User u4 = new User(null, "Ana Clara", "anaclara@gmail.com");
            User u5 = new User(null, "Carlos Eduardo", "carlos@gmail.com");
            User u6 = new User(null, "Beatriz Silva", "bia.silva@gmail.com");
            User u7 = new User(null, "Pedro Henrique", "pedro.h@gmail.com");
            User u8 = new User(null, "Julia Ribeiro", "julia.ribeiro@gmail.com");
            User u9 = new User(null, "Marcos Vinicius", "marcos.v@gmail.com");
            User u10 = new User(null, "Fernanda Souza", "fernanda.s@gmail.com");

            Track t1 = new Track(null, "Curso HTML", "Curso sobre HTML", 3);
            Track t2 = new Track(null, "Curso CSS", "Curso sobre CSS e Tailwind", 2);
            Track t3 = new Track(null, "Curso Javascript", "Fundamentos de JavaScript moderno", 5);
            Track t4 = new Track(null, "Curso Typescript", "Introdução ao TypeScript e tipagem avançada", 4);
            Track t5 = new Track(null, "Curso Java", "Programação orientada a objetos com Java", 8);
            Track t6 = new Track(null, "Curso Spring Boot", "API REST com Spring Boot", 10);
            Track t7 = new Track(null, "Curso SQL", "Modelagem e consultas SQL", 6);
            Track t8 = new Track(null, "Curso Python", "Lógica, listas, dicionários e aplicações práticas", 7);
            Track t9 = new Track(null, "Curso React", "React + Hooks + integração com API", 9);
            Track t10 = new Track(null, "Curso DevOps", "Docker, CI/CD e boas práticas de deploy", 12);

            List<User> users = new ArrayList<>();
            users.add(u1);
            users.add(u2);
            users.add(u3);
            users.add(u4);
            users.add(u5);
            users.add(u6);
            users.add(u7);
            users.add(u8);
            users.add(u9);
            users.add(u10);

            List<Track> tracks = new ArrayList<>();
            tracks.add(t1);
            tracks.add(t2);
            tracks.add(t3);
            tracks.add(t4);
            tracks.add(t5);
            tracks.add(t6);
            tracks.add(t7);
            tracks.add(t8);
            tracks.add(t9);
            tracks.add(t10);

            userRepository.saveAll(users);
            trackRepository.saveAll(tracks);
        };
    }
}
