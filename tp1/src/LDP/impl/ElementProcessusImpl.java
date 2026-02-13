/**
 */
package LDP.impl;

import LDP.ElementProcessus;
import LDP.LDPPackage;

import java.util.Collection;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.emf.ecore.util.EObjectWithInverseResolvingEList;
import org.eclipse.emf.ecore.util.InternalEList;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Element Processus</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link LDP.impl.ElementProcessusImpl#getName <em>Name</em>}</li>
 *   <li>{@link LDP.impl.ElementProcessusImpl#getSuivante <em>Suivante</em>}</li>
 *   <li>{@link LDP.impl.ElementProcessusImpl#getPrecedente <em>Precedente</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ElementProcessusImpl extends MinimalEObjectImpl.Container implements ElementProcessus {
	/**
	 * The default value of the '{@link #getName() <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getName()
	 * @generated
	 * @ordered
	 */
	protected static final String NAME_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getName() <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getName()
	 * @generated
	 * @ordered
	 */
	protected String name = NAME_EDEFAULT;

	/**
	 * The cached value of the '{@link #getSuivante() <em>Suivante</em>}' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSuivante()
	 * @generated
	 * @ordered
	 */
	protected EList<ElementProcessus> suivante;

	/**
	 * The cached value of the '{@link #getPrecedente() <em>Precedente</em>}' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPrecedente()
	 * @generated
	 * @ordered
	 */
	protected EList<ElementProcessus> precedente;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ElementProcessusImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return LDPPackage.Literals.ELEMENT_PROCESSUS;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getName() {
		return name;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setName(String newName) {
		String oldName = name;
		name = newName;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, LDPPackage.ELEMENT_PROCESSUS__NAME, oldName, name));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<ElementProcessus> getSuivante() {
		if (suivante == null) {
			suivante = new EObjectWithInverseResolvingEList.ManyInverse<ElementProcessus>(ElementProcessus.class, this, LDPPackage.ELEMENT_PROCESSUS__SUIVANTE, LDPPackage.ELEMENT_PROCESSUS__PRECEDENTE);
		}
		return suivante;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<ElementProcessus> getPrecedente() {
		if (precedente == null) {
			precedente = new EObjectWithInverseResolvingEList.ManyInverse<ElementProcessus>(ElementProcessus.class, this, LDPPackage.ELEMENT_PROCESSUS__PRECEDENTE, LDPPackage.ELEMENT_PROCESSUS__SUIVANTE);
		}
		return precedente;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public NotificationChain eInverseAdd(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case LDPPackage.ELEMENT_PROCESSUS__SUIVANTE:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getSuivante()).basicAdd(otherEnd, msgs);
			case LDPPackage.ELEMENT_PROCESSUS__PRECEDENTE:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getPrecedente()).basicAdd(otherEnd, msgs);
		}
		return super.eInverseAdd(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case LDPPackage.ELEMENT_PROCESSUS__SUIVANTE:
				return ((InternalEList<?>)getSuivante()).basicRemove(otherEnd, msgs);
			case LDPPackage.ELEMENT_PROCESSUS__PRECEDENTE:
				return ((InternalEList<?>)getPrecedente()).basicRemove(otherEnd, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case LDPPackage.ELEMENT_PROCESSUS__NAME:
				return getName();
			case LDPPackage.ELEMENT_PROCESSUS__SUIVANTE:
				return getSuivante();
			case LDPPackage.ELEMENT_PROCESSUS__PRECEDENTE:
				return getPrecedente();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case LDPPackage.ELEMENT_PROCESSUS__NAME:
				setName((String)newValue);
				return;
			case LDPPackage.ELEMENT_PROCESSUS__SUIVANTE:
				getSuivante().clear();
				getSuivante().addAll((Collection<? extends ElementProcessus>)newValue);
				return;
			case LDPPackage.ELEMENT_PROCESSUS__PRECEDENTE:
				getPrecedente().clear();
				getPrecedente().addAll((Collection<? extends ElementProcessus>)newValue);
				return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
			case LDPPackage.ELEMENT_PROCESSUS__NAME:
				setName(NAME_EDEFAULT);
				return;
			case LDPPackage.ELEMENT_PROCESSUS__SUIVANTE:
				getSuivante().clear();
				return;
			case LDPPackage.ELEMENT_PROCESSUS__PRECEDENTE:
				getPrecedente().clear();
				return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
			case LDPPackage.ELEMENT_PROCESSUS__NAME:
				return NAME_EDEFAULT == null ? name != null : !NAME_EDEFAULT.equals(name);
			case LDPPackage.ELEMENT_PROCESSUS__SUIVANTE:
				return suivante != null && !suivante.isEmpty();
			case LDPPackage.ELEMENT_PROCESSUS__PRECEDENTE:
				return precedente != null && !precedente.isEmpty();
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		if (eIsProxy()) return super.toString();

		StringBuilder result = new StringBuilder(super.toString());
		result.append(" (name: ");
		result.append(name);
		result.append(')');
		return result.toString();
	}

} //ElementProcessusImpl
