package service;

import java.awt.PageAttributes.MediaType;
import java.util.List;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.ws.rs.Consumes;
import javax.ws.rs.FormParam;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.PUT;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;

import metier.BankLocal;
import metier.enties.Compte;
@Stateless
@Path("/")
public class BanqueServiceRest {

    @EJB
	BankLocal service;
    
    @POST  
    @Path("/comptes")
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
	@Consumes(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    public Compte addCompte(Compte cp) {
		return service.addCompte(cp);
	}
    @GET
    @Path("/comptes/{code}")
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)

	public Compte getCompte(@PathParam(value="code")long code) {
		return service.getCompte(code);
	}
    @GET
    @Path("/comptes")
//   @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    @Produces({javax.ws.rs.core.MediaType.APPLICATION_JSON,javax.ws.rs.core.MediaType.APPLICATION_XML})
    public List<Compte> listCompte() {
		return service.listCompte();
	}
    @PUT
    @Path("/comptes/verser")
    @Consumes(javax.ws.rs.core.MediaType.APPLICATION_FORM_URLENCODED)
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
	public void verser(@FormParam(value="code")  long code,
			           @FormParam(value="montant") double mt) {try {
			        	    service.verser(code, mt);
			           } catch (Exception e) {
			               e.printStackTrace(); 
			               throw new RuntimeException("bad getWay on  verser: " + e.getMessage());
			           }

	}
    @PUT
    @Path("/comptes/retire")
	public void retire(@FormParam(value="code")  long code,
	                   @FormParam(value="montant") double mt) {
		service.retire(code, mt);
	}
    @PUT
    @Path("/comptes/virement")
	public void virement(@FormParam(value="cp1")  long cp1,
			             @FormParam(value="cp2") long cp2,
			             @FormParam(value="montant") double mt) {
		service.virement(cp1, cp2, mt);
	}
}
