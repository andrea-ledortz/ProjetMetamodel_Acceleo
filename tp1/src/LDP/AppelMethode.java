/**
 */
package LDP;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Appel Methode</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link LDP.AppelMethode#getMethodName <em>Method Name</em>}</li>
 *   <li>{@link LDP.AppelMethode#getTargetObject <em>Target Object</em>}</li>
 *   <li>{@link LDP.AppelMethode#getArguments <em>Arguments</em>}</li>
 *   <li>{@link LDP.AppelMethode#getReturnValue <em>Return Value</em>}</li>
 * </ul>
 *
 * @see LDP.LDPPackage#getAppelMethode()
 * @model
 * @generated
 */
public interface AppelMethode extends Action {
	/**
	 * Returns the value of the '<em><b>Method Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Method Name</em>' attribute.
	 * @see #setMethodName(String)
	 * @see LDP.LDPPackage#getAppelMethode_MethodName()
	 * @model required="true"
	 * @generated
	 */
	String getMethodName();

	/**
	 * Sets the value of the '{@link LDP.AppelMethode#getMethodName <em>Method Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Method Name</em>' attribute.
	 * @see #getMethodName()
	 * @generated
	 */
	void setMethodName(String value);

	/**
	 * Returns the value of the '<em><b>Target Object</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Target Object</em>' reference.
	 * @see #setTargetObject(Action)
	 * @see LDP.LDPPackage#getAppelMethode_TargetObject()
	 * @model required="true"
	 * @generated
	 */
	Action getTargetObject();

	/**
	 * Sets the value of the '{@link LDP.AppelMethode#getTargetObject <em>Target Object</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Target Object</em>' reference.
	 * @see #getTargetObject()
	 * @generated
	 */
	void setTargetObject(Action value);

	/**
	 * Returns the value of the '<em><b>Arguments</b></em>' reference list.
	 * The list contents are of type {@link LDP.Action}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Arguments</em>' reference list.
	 * @see LDP.LDPPackage#getAppelMethode_Arguments()
	 * @model
	 * @generated
	 */
	EList<Action> getArguments();

	/**
	 * Returns the value of the '<em><b>Return Value</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Return Value</em>' reference.
	 * @see #setReturnValue(Action)
	 * @see LDP.LDPPackage#getAppelMethode_ReturnValue()
	 * @model
	 * @generated
	 */
	Action getReturnValue();

	/**
	 * Sets the value of the '{@link LDP.AppelMethode#getReturnValue <em>Return Value</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Return Value</em>' reference.
	 * @see #getReturnValue()
	 * @generated
	 */
	void setReturnValue(Action value);

} // AppelMethode
