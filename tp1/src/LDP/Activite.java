/**
 */
package LDP;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Activite</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link LDP.Activite#getAction <em>Action</em>}</li>
 * </ul>
 *
 * @see LDP.LDPPackage#getActivite()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='nomUnique'"
 *        annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot nomUnique='Activite.allInstances()-&gt;isUnique(a | a.name)'"
 * @generated
 */
public interface Activite extends ElementProcessus {
	/**
	 * Returns the value of the '<em><b>Action</b></em>' containment reference list.
	 * The list contents are of type {@link LDP.Action}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Action</em>' containment reference list.
	 * @see LDP.LDPPackage#getActivite_Action()
	 * @model containment="true"
	 * @generated
	 */
	EList<Action> getAction();

} // Activite
