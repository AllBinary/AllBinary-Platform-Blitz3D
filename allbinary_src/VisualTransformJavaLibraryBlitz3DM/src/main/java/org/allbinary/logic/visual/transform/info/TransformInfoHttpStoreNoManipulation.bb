; jpackage org.allbinary.logic.visual.transform.info
; jclass TransformInfoHttpStoreNoManipulation extends TransformInfoHttpStore
Global TransformInfoHttpStoreNoManipulation__sinit% = 0
Function TransformInfoHttpStoreNoManipulation__clinit%()
    If (TransformInfoHttpStoreNoManipulation__sinit <> 0) Then
        Return 0
    EndIf
    TransformInfoHttpStoreNoManipulation__sinit = 1
    TransformInfoHttpStore__clinit()
    Return 0
    Return 0
End Function
Function TransformInfoHttpStoreNoManipulation__initFields%(this%)
    Return 0
    Return 0
End Function
Function TransformInfoHttpStoreNoManipulation__init_2%(this%, p_propertiesHashMap%, p_pageContext%)
    Local l_propertiesHashMap%, l_pageContext%
    l_propertiesHashMap = p_propertiesHashMap
    l_pageContext = p_pageContext
    TransformInfoHttpStore__init_2(this, l_propertiesHashMap, l_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoHttpStoreNoManipulation__initFields(this)
    Return 0
    Return 0
End Function
Function TransformInfoHttpStoreNoManipulation__new_2%(p_propertiesHashMap%, p_pageContext%)
    Local this%
    TransformInfoHttpStoreNoManipulation__clinit()
    this = jnew(jcid_TransformInfoHttpStoreNoManipulation, jsize_TransformInfoHttpStoreNoManipulation)
    TransformInfoHttpStoreNoManipulation__init_2(this, p_propertiesHashMap, p_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformInfoHttpStoreNoManipulation__m_setObjectConfigFile_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    jm_setObjectConfigFileName_1__hS(this, l_value)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setObjectConfigInterface_1__hU(this, jm_getInstance_2__hOU(TransformInfoObjectConfigNoManipulationFactory__s_getInstance_0(), this, jm_getObjectConfigFilePath_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoHttpStoreNoManipulation__m_setObjectConfig_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    jthrow(Exception__new_1(jr_str(jls_5680a1cbb8a3dec0)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_5680a1cbb8a3dec0 "Should not set from config"

