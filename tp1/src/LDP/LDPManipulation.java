package LDP;

import org.eclipse.emf.common.util.TreeIterator;
import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.xmi.XMLResource;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;
import org.eclipse.emf.ecore.xmi.impl.XMLMapImpl;

import LDP.*;

public class LDPManipulation {

	public void sauverModele(String uri, EObject root) {
		   Resource resource = null;
		   try {
		      URI uriUri = URI.createURI(uri);
		      Resource.Factory.Registry.INSTANCE.getExtensionToFactoryMap().put("xmi", new XMIResourceFactoryImpl());
		      resource = (new ResourceSetImpl()).createResource(uriUri);
		      resource.getContents().add(root);
		      resource.save(null);
		   } catch (Exception e) {
		      System.err.println("ERREUR sauvegarde du modèle : "+e);
		      e.printStackTrace();
		   }
		}

		public Resource chargerModele(String uri, EPackage pack) {
		   Resource resource = null;
		   try {
		      URI uriUri = URI.createURI(uri);
		      Resource.Factory.Registry.INSTANCE.getExtensionToFactoryMap().put("xmi", new XMIResourceFactoryImpl());
		      resource = (new ResourceSetImpl()).createResource(uriUri);
		      XMLResource.XMLMap xmlMap = new XMLMapImpl();
		      xmlMap.setNoNamespacePackage(pack);
		      java.util.Map options = new java.util.HashMap();
		      options.put(XMLResource.OPTION_XML_MAP, xmlMap);
		      resource.load(options);
		   }
		   catch(Exception e) {
		      System.err.println("ERREUR chargement du modèle : "+e);
		      e.printStackTrace();
		   }
		   return resource;
		}
		
		public Processus getProcessusInModel(String modelFile) {
			Resource resource = chargerModele(modelFile, LDPPackage.eINSTANCE);
			if (resource == null) {
				System.err.println(" Erreur de chargement du modèle");
				return null;
			}

			TreeIterator it = resource.getAllContents();

			Processus proc = null;
			while(it.hasNext()) {
			   EObject obj = (EObject) it.next();
			   if (obj instanceof Processus) {
			      proc = (Processus) obj;
			      break;
			   }
			}
			return proc;
		}
	
		
		/**
		 *  Affiche à l'écran la séquence ordonnée des activités d'un processus
		 *  @param proc le processus à afficher
		 */
		public void printProcessus(Processus proc) {
		    ElementProcessus act = proc.getDebut().getReference();
		    while(act!=null) {
		    	System.out.println("-"+act.getName());
		    	act=(ElementProcessus) act.getSuivante();
		    }
		}
		
		/*public void executerEtape(Processus proc, String baseUri) {
		    if (proc == null) return;

		    Activite prochaine;
		    if (proc.getActivites() == null) {
		        prochaine = (Activite) proc.getDebut().getReference();
		    } else {
		       // prochaine = ((ElementProcessus) proc.getActivites()).getSuivante();
		    }

		    if (prochaine != null) {
		        proc.setActiviteCourante(prochaine);
		        System.out.println("Exécution : passage à l'activité " + prochaine.getName());
		        this.sauverModele(baseUri + "_" + prochaine.getName() + ".xmi", proc);
		    } else {
		        System.out.println("Fin du processus atteinte ou aucune activité suivante.");
		    }
		}
		
		/**
		 * Dans un processus, insère une nouvelle activité après une certaine activité que l'on 
		 * retrouvera à partir de son Name.
		 * @param proc le processus 
		 * @param activiteCherchee le Name de l'activité cherchée
		 * @param nouvelleActivite le Name de la nouvelle activité à rajouter
		 *
		public void addActivite(Processus proc, String activiteCherchee, String nouvelleActivite) {			
			Activite nouvelle = LDPFactory.eINSTANCE.createActivite();
			nouvelle.setName(nouvelleActivite);
		    Activite existante = null;
		    for (Activite a : proc.getActivites()) {
		        if (a.getName().equals(activiteCherchee)) {
		            existante = a;
		            break;
		        }
		    }
		    if (existante != null) {
		        Activite ancienneSuivante = (Activite) existante.getSuivante();
		        proc.getActivites().add(nouvelle);
		        existante.setSuivante(nouvelle);
		        nouvelle.setSuivante(ancienneSuivante);
		        System.out.println("Activité '" + nouvelleActivite + "' insérée après '" + activiteCherchee + "'");
		    } else {
		        System.err.println("Activité '" + activiteCherchee + "' introuvable.");
		    }
		}*/
		
		public static void main(String argv[]) {
			
			LDPManipulation manip = new LDPManipulation();
			Processus p = manip.getProcessusInModel("model/Processus.xmi");
			System.out.println(" *** modèle chargé *** \n");
			
			manip.printProcessus(p);
			
			//manip.addActivite(p, "A", "Nouvelle");	
			
			manip.printProcessus(p);
			
			manip.sauverModele("model/Nouveau.xmi",p);
			
			System.out.println(" ***terminé *** \n");
		}
}