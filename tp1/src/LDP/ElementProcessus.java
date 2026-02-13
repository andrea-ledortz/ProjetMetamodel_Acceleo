/**
 */
package LDP;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Element Processus</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link LDP.ElementProcessus#getName <em>Name</em>}</li>
 *   <li>{@link LDP.ElementProcessus#getSuivante <em>Suivante</em>}</li>
 *   <li>{@link LDP.ElementProcessus#getPrecedente <em>Precedente</em>}</li>
 * </ul>
 *
 * @see LDP.LDPPackage#getElementProcessus()
 * @model
 * @generated
 */
public interface ElementProcessus extends EObject {
	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see LDP.LDPPackage#getElementProcessus_Name()
	 * @model required="true"
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link LDP.ElementProcessus#getName <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name</em>' attribute.
	 * @see #getName()
	 * @generated
	 */
	void setName(String value);

	/**
	 * Returns the value of the '<em><b>Suivante</b></em>' reference list.
	 * The list contents are of type {@link LDP.ElementProcessus}.
	 * It is bidirectional and its opposite is '{@link LDP.ElementProcessus#getPrecedente <em>Precedente</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Suivante</em>' reference list.
	 * @see LDP.LDPPackage#getElementProcessus_Suivante()
	 * @see LDP.ElementProcessus#getPrecedente
	 * @model opposite="precedente"
	 * @generated
	 */
	EList<ElementProcessus> getSuivante();

	/**
	 * Returns the value of the '<em><b>Precedente</b></em>' reference list.
	 * The list contents are of type {@link LDP.ElementProcessus}.
	 * It is bidirectional and its opposite is '{@link LDP.ElementProcessus#getSuivante <em>Suivante</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Precedente</em>' reference list.
	 * @see LDP.LDPPackage#getElementProcessus_Precedente()
	 * @see LDP.ElementProcessus#getSuivante
	 * @model opposite="suivante"
	 * @generated
	 */
	EList<ElementProcessus> getPrecedente();

} // ElementProcessus
