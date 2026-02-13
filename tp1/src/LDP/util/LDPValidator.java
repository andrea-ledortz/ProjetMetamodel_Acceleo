/**
 */
package LDP.util;

import LDP.*;

import java.util.Map;

import org.eclipse.emf.common.util.Diagnostic;
import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.ResourceLocator;

import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.util.EObjectValidator;

/**
 * <!-- begin-user-doc -->
 * The <b>Validator</b> for the model.
 * <!-- end-user-doc -->
 * @see LDP.LDPPackage
 * @generated
 */
public class LDPValidator extends EObjectValidator {
	/**
	 * The cached model package
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final LDPValidator INSTANCE = new LDPValidator();

	/**
	 * A constant for the {@link org.eclipse.emf.common.util.Diagnostic#getSource() source} of diagnostic {@link org.eclipse.emf.common.util.Diagnostic#getCode() codes} from this package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.emf.common.util.Diagnostic#getSource()
	 * @see org.eclipse.emf.common.util.Diagnostic#getCode()
	 * @generated
	 */
	public static final String DIAGNOSTIC_SOURCE = "LDP";

	/**
	 * A constant with a fixed name that can be used as the base value for additional hand written constants.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final int GENERATED_DIAGNOSTIC_CODE_COUNT = 0;

	/**
	 * A constant with a fixed name that can be used as the base value for additional hand written constants in a derived class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static final int DIAGNOSTIC_CODE_COUNT = GENERATED_DIAGNOSTIC_CODE_COUNT;

	/**
	 * Creates an instance of the switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public LDPValidator() {
		super();
	}

	/**
	 * Returns the package of this validator switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EPackage getEPackage() {
	  return LDPPackage.eINSTANCE;
	}

	/**
	 * Calls <code>validateXXX</code> for the corresponding classifier of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected boolean validate(int classifierID, Object value, DiagnosticChain diagnostics, Map<Object, Object> context) {
		switch (classifierID) {
			case LDPPackage.PROCESSUS:
				return validateProcessus((Processus)value, diagnostics, context);
			case LDPPackage.ELEMENT_PROCESSUS:
				return validateElementProcessus((ElementProcessus)value, diagnostics, context);
			case LDPPackage.ACTIVITE:
				return validateActivite((Activite)value, diagnostics, context);
			case LDPPackage.FOURCHE:
				return validateFourche((Fourche)value, diagnostics, context);
			case LDPPackage.JONCTION:
				return validateJonction((Jonction)value, diagnostics, context);
			case LDPPackage.PSEUDO_ETAT:
				return validatePseudoEtat((PseudoEtat)value, diagnostics, context);
			case LDPPackage.DEBUT:
				return validateDebut((Debut)value, diagnostics, context);
			case LDPPackage.FIN:
				return validateFin((Fin)value, diagnostics, context);
			case LDPPackage.ACTION:
				return validateAction((Action)value, diagnostics, context);
			case LDPPackage.INITIALISATION:
				return validateInitialisation((Initialisation)value, diagnostics, context);
			case LDPPackage.INSTANTIATION:
				return validateInstantiation((Instantiation)value, diagnostics, context);
			case LDPPackage.APPEL_METHODE:
				return validateAppelMethode((AppelMethode)value, diagnostics, context);
			case LDPPackage.TYPE_PRIMITIVE:
				return validateTypePrimitive((TypePrimitive)value, diagnostics, context);
			default:
				return true;
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateProcessus(Processus processus, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(processus, diagnostics, context)) return false;
		boolean result = validate_EveryMultiplicityConforms(processus, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryDataValueConforms(processus, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryReferenceIsContained(processus, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryBidirectionalReferenceIsPaired(processus, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryProxyResolves(processus, diagnostics, context);
		if (result || diagnostics != null) result &= validate_UniqueID(processus, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryKeyUnique(processus, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryMapEntryUnique(processus, diagnostics, context);
		if (result || diagnostics != null) result &= validateProcessus_UnSeulSansPrecedent(processus, diagnostics, context);
		if (result || diagnostics != null) result &= validateProcessus_UnSeulSansSuivant(processus, diagnostics, context);
		return result;
	}

	/**
	 * Validates the UnSeulSansSuivant constraint of '<em>Processus</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateProcessus_UnSeulSansSuivant(Processus processus, DiagnosticChain diagnostics, Map<Object, Object> context) {
		// TODO implement the constraint
		// -> specify the condition that violates the constraint
		// -> verify the diagnostic details, including severity, code, and message
		// Ensure that you remove @generated or mark it @generated NOT
		if (false) {
			if (diagnostics != null) {
				diagnostics.add
					(createDiagnostic
						(Diagnostic.ERROR,
						 DIAGNOSTIC_SOURCE,
						 0,
						 "_UI_GenericConstraint_diagnostic",
						 new Object[] { "UnSeulSansSuivant", getObjectLabel(processus, context) },
						 new Object[] { processus },
						 context));
			}
			return false;
		}
		return true;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateElementProcessus(ElementProcessus elementProcessus, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(elementProcessus, diagnostics, context);
	}

	/**
	 * Validates the UnSeulSansPrecedent constraint of '<em>Processus</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateProcessus_UnSeulSansPrecedent(Processus processus, DiagnosticChain diagnostics, Map<Object, Object> context) {
		// TODO implement the constraint
		// -> specify the condition that violates the constraint
		// -> verify the diagnostic details, including severity, code, and message
		// Ensure that you remove @generated or mark it @generated NOT
		if (false) {
			if (diagnostics != null) {
				diagnostics.add
					(createDiagnostic
						(Diagnostic.ERROR,
						 DIAGNOSTIC_SOURCE,
						 0,
						 "_UI_GenericConstraint_diagnostic",
						 new Object[] { "UnSeulSansPrecedent", getObjectLabel(processus, context) },
						 new Object[] { processus },
						 context));
			}
			return false;
		}
		return true;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateActivite(Activite activite, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(activite, diagnostics, context)) return false;
		boolean result = validate_EveryMultiplicityConforms(activite, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryDataValueConforms(activite, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryReferenceIsContained(activite, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryBidirectionalReferenceIsPaired(activite, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryProxyResolves(activite, diagnostics, context);
		if (result || diagnostics != null) result &= validate_UniqueID(activite, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryKeyUnique(activite, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryMapEntryUnique(activite, diagnostics, context);
		if (result || diagnostics != null) result &= validateActivite_nomUnique(activite, diagnostics, context);
		return result;
	}

	/**
	 * Validates the nomUnique constraint of '<em>Activite</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateActivite_nomUnique(Activite activite, DiagnosticChain diagnostics, Map<Object, Object> context) {
		// TODO implement the constraint
		// -> specify the condition that violates the constraint
		// -> verify the diagnostic details, including severity, code, and message
		// Ensure that you remove @generated or mark it @generated NOT
		if (false) {
			if (diagnostics != null) {
				diagnostics.add
					(createDiagnostic
						(Diagnostic.ERROR,
						 DIAGNOSTIC_SOURCE,
						 0,
						 "_UI_GenericConstraint_diagnostic",
						 new Object[] { "nomUnique", getObjectLabel(activite, context) },
						 new Object[] { activite },
						 context));
			}
			return false;
		}
		return true;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateFourche(Fourche fourche, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(fourche, diagnostics, context)) return false;
		boolean result = validate_EveryMultiplicityConforms(fourche, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryDataValueConforms(fourche, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryReferenceIsContained(fourche, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryBidirectionalReferenceIsPaired(fourche, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryProxyResolves(fourche, diagnostics, context);
		if (result || diagnostics != null) result &= validate_UniqueID(fourche, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryKeyUnique(fourche, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryMapEntryUnique(fourche, diagnostics, context);
		if (result || diagnostics != null) result &= validateFourche_auMoinsDeuxSuivants(fourche, diagnostics, context);
		return result;
	}

	/**
	 * Validates the auMoinsDeuxSuivants constraint of '<em>Fourche</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateFourche_auMoinsDeuxSuivants(Fourche fourche, DiagnosticChain diagnostics, Map<Object, Object> context) {
		// TODO implement the constraint
		// -> specify the condition that violates the constraint
		// -> verify the diagnostic details, including severity, code, and message
		// Ensure that you remove @generated or mark it @generated NOT
		if (false) {
			if (diagnostics != null) {
				diagnostics.add
					(createDiagnostic
						(Diagnostic.ERROR,
						 DIAGNOSTIC_SOURCE,
						 0,
						 "_UI_GenericConstraint_diagnostic",
						 new Object[] { "auMoinsDeuxSuivants", getObjectLabel(fourche, context) },
						 new Object[] { fourche },
						 context));
			}
			return false;
		}
		return true;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateJonction(Jonction jonction, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(jonction, diagnostics, context)) return false;
		boolean result = validate_EveryMultiplicityConforms(jonction, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryDataValueConforms(jonction, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryReferenceIsContained(jonction, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryBidirectionalReferenceIsPaired(jonction, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryProxyResolves(jonction, diagnostics, context);
		if (result || diagnostics != null) result &= validate_UniqueID(jonction, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryKeyUnique(jonction, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryMapEntryUnique(jonction, diagnostics, context);
		if (result || diagnostics != null) result &= validateJonction_auMoinsDeuxPrecedents(jonction, diagnostics, context);
		return result;
	}

	/**
	 * Validates the auMoinsDeuxPrecedents constraint of '<em>Jonction</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateJonction_auMoinsDeuxPrecedents(Jonction jonction, DiagnosticChain diagnostics, Map<Object, Object> context) {
		// TODO implement the constraint
		// -> specify the condition that violates the constraint
		// -> verify the diagnostic details, including severity, code, and message
		// Ensure that you remove @generated or mark it @generated NOT
		if (false) {
			if (diagnostics != null) {
				diagnostics.add
					(createDiagnostic
						(Diagnostic.ERROR,
						 DIAGNOSTIC_SOURCE,
						 0,
						 "_UI_GenericConstraint_diagnostic",
						 new Object[] { "auMoinsDeuxPrecedents", getObjectLabel(jonction, context) },
						 new Object[] { jonction },
						 context));
			}
			return false;
		}
		return true;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validatePseudoEtat(PseudoEtat pseudoEtat, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(pseudoEtat, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateDebut(Debut debut, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(debut, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateFin(Fin fin, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(fin, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateAction(Action action, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(action, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateInitialisation(Initialisation initialisation, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(initialisation, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateInstantiation(Instantiation instantiation, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(instantiation, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateAppelMethode(AppelMethode appelMethode, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(appelMethode, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateTypePrimitive(TypePrimitive typePrimitive, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return true;
	}

	/**
	 * Returns the resource locator that will be used to fetch messages for this validator's diagnostics.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ResourceLocator getResourceLocator() {
		// TODO
		// Specialize this to return a resource locator for messages specific to this validator.
		// Ensure that you remove @generated or mark it @generated NOT
		return super.getResourceLocator();
	}

} //LDPValidator
