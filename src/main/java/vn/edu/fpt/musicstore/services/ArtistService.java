package vn.edu.fpt.musicstore.services;

import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import vn.edu.fpt.musicstore.entities.Artist;

import org.springframework.stereotype.Service;
import vn.edu.fpt.musicstore.repositories.ArtistRepository;

import java.util.List;

@Service
public class ArtistService {
    private ArtistRepository artistRepository;


    public ArtistService(ArtistRepository artistRepository) {
        this.artistRepository = artistRepository;
    }

    // phuong thuc lay tat ca Artist
    @Transactional
    public List<Artist> getAll() {
        return artistRepository.findAll();
    }

    //viet 1 phuong thuc them 1 artist moi -> save return ve 1 object (được managed) tức nằm trong PC
    @Transactional
    public Artist save(Artist aritst) {
        return artistRepository.save(aritst);
    }

    //Viet 1 phuong thuc lay 1 artist theo Id
    @Transactional
    public Artist getArtistById(Integer id) {
        return artistRepository.findById(id).orElse(new Artist(-1, "Default Name"));
    }

    public void deleteById(int id) {
        this.artistRepository.deleteById(id);
    }

    // lay ten nghe si theo id
    @Transactional
    public String getArtistNameById(int id) {
        Artist artist = this.artistRepository.getReferenceById(id); //getById bị lac hau thay bang ,getReferenceById()
        System.out.println("After getById");
        System.out.println("Before getName");
        String name = artist.getName();
        System.out.println("After getName");
        return name;
    }

    // Persistence Context -> sau getReference -- > object sẽ được managed
    @Transactional
    public void renameArtistNameById(int id, String newName) {
        Artist artist = this.artistRepository.getReferenceById(id);
        artist.setName(newName);
//        artistRepository.save(artist);
    }

    //viet mot phuong thuc lay danh sach artist (co phan trang )
    //vD -> trang2, moi trang 5 item
    public Page<Artist> getAllArtists(Integer pageNo, Integer pageSize) {
        Pageable pageable = PageRequest.of(pageNo - 1, pageSize);

        return artistRepository.findAll(pageable);
    }

    // viet 1 phuong thuc lay mot danh sach artist chua ten (containing name) "tung"
    public List<Artist> getListArtistByName(String name) {
        return artistRepository.getByNameContaining(name);
    }

    // viet 1 phuong thuc lay 1 ds artist có id lon hon (>250)
    public List<Artist> findByIdGreaterThan(int id) {
        return artistRepository.getByIdGreaterThan(id);
    }
}
