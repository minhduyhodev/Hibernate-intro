package vn.edu.fpt.musicstore;

import vn.edu.fpt.musicstore.entities.Artist;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import vn.edu.fpt.musicstore.services.ArtistService;

import java.util.List;

@SpringBootApplication
public class App {

    public static void main(String[] args) {
        ConfigurableApplicationContext ctx = SpringApplication.run(App.class, args);

        ArtistService artistService = ctx.getBean(ArtistService.class);

        System.out.println("==> Thêm artist moi <==");
//        Artist artist = new Artist();
//        artist.setName("bang kieu");
        artistService.save(new Artist("bang kieu"));

        System.out.println("==> Danh sach artist <==");
        List<Artist> list = artistService.getAll();

        for (Artist ar : list) {
            System.out.println(ar.getName());
        }


        System.out.println("==> đổi tên nghệ sĩ <==");
        artistService.renameArtistNameById(1, "Minh Duy");

    }
}
