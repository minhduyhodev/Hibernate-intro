package vn.edu.fpt.musicstore.repositories;


import vn.edu.fpt.musicstore.entities.Artist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

//genergic type
@Repository
public interface ArtistRepository extends JpaRepository<Artist, Integer> {
    // magic methods
    List<Artist> getByNameContaining(String name);

    List<Artist> getByIdGreaterThan(int idIsGreaterThan);


}
