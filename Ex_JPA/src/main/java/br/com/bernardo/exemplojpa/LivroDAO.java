package br.com.bernardo.exemplojpa;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class LivroDAO {
	protected static LivroDAO livroDAO = null;
	
	protected LivroDAO() {
	}
	
	public static LivroDAO getInstance() {
		if(livroDAO==null) livroDAO = new LivroDAO();
		return livroDAO;
	}
	
	public void inserir(Livro livro) {
		EntityManager em = Persistence.
				createEntityManagerFactory("livroPU");
		EntityManager em = emf.createEntityManager();
		
		em.persist(livro);
	}
	
	public void excluir(Livro livro) {
		EntityManager em = Persistence.
				createEntityManagerFactory("livroPU");
		EntityManager em = emf.createEntityManager();

		em.remove(livro);
	}
	
	public void alterar(Livro livro) {
		EntityManager em = Persistence.
				createEntityManagerFactory("livroPU");
		EntityManager em = emf.createEntityManager();
		
		em.merge(livro);
	}
	
	public List<Livro> listar(Livro livro) {
		EntityManager em = Persistence.
				createEntityManagerFactory("livroPU");
		EntityManager em = emf.createEntityManager();
		Query q = em.createQuery("from Livro");
		List<Livro> resultados = q.getResultList();
		return resultados;
		
		em.persist(livro);
	}
}
