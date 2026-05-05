package saludo_springboot.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import saludo_springboot.model.Saludo;
public interface SaludoRepository extends JpaRepository<Saludo,Long>{}