/**
 */
package LDP;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Initialisation</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link LDP.Initialisation#getInitialValue <em>Initial Value</em>}</li>
 *   <li>{@link LDP.Initialisation#getType <em>Type</em>}</li>
 * </ul>
 *
 * @see LDP.LDPPackage#getInitialisation()
 * @model
 * @generated
 */
public interface Initialisation extends Action {
	/**
	 * Returns the value of the '<em><b>Initial Value</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Initial Value</em>' attribute.
	 * @see #setInitialValue(String)
	 * @see LDP.LDPPackage#getInitialisation_InitialValue()
	 * @model
	 * @generated
	 */
	String getInitialValue();

	/**
	 * Sets the value of the '{@link LDP.Initialisation#getInitialValue <em>Initial Value</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Initial Value</em>' attribute.
	 * @see #getInitialValue()
	 * @generated
	 */
	void setInitialValue(String value);

	/**
	 * Returns the value of the '<em><b>Type</b></em>' attribute.
	 * The literals are from the enumeration {@link LDP.TypePrimitive}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Type</em>' attribute.
	 * @see LDP.TypePrimitive
	 * @see #setType(TypePrimitive)
	 * @see LDP.LDPPackage#getInitialisation_Type()
	 * @model required="true"
	 * @generated
	 */
	TypePrimitive getType();

	/**
	 * Sets the value of the '{@link LDP.Initialisation#getType <em>Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Type</em>' attribute.
	 * @see LDP.TypePrimitive
	 * @see #getType()
	 * @generated
	 */
	void setType(TypePrimitive value);

} // Initialisation
