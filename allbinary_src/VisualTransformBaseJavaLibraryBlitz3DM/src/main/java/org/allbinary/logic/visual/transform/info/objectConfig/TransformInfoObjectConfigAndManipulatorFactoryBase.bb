; jpackage org.allbinary.logic.visual.transform.info.objectConfig
; jclass TransformInfoObjectConfigAndManipulatorFactoryBase extends Object implements TransformInfoObjectConfigAndManipulatorFactoryInterface
; jfield TransformInfoObjectConfigAndManipulatorFactoryBase commonStrings
Global TransformInfoObjectConfigAndManipulatorFactoryBase__sinit% = 0
Function TransformInfoObjectConfigAndManipulatorFactoryBase__clinit%()
    If (TransformInfoObjectConfigAndManipulatorFactoryBase__sinit <> 0) Then
        Return 0
    EndIf
    TransformInfoObjectConfigAndManipulatorFactoryBase__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function TransformInfoObjectConfigAndManipulatorFactoryBase__initFields%(this%)
    TransformInfoObjectConfigAndManipulatorFactoryBase__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoObjectConfigAndManipulatorFactoryBase__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return TransformInfoObjectConfigAndManipulatorFactoryBase__initFields(this)
    Return 0
End Function
Function TransformInfoObjectConfigAndManipulatorFactoryBase__new_0%()
    Local this%
    TransformInfoObjectConfigAndManipulatorFactoryBase__clinit()
    this = jnew(jcid_TransformInfoObjectConfigAndManipulatorFactoryBase, jsize_TransformInfoObjectConfigAndManipulatorFactoryBase)
    TransformInfoObjectConfigAndManipulatorFactoryBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformInfoObjectConfigAndManipulatorFactoryBase__m_getInstance_3__pOOO%(this%, p_abeClientInformation%, p_transformInfoInterface%, p_objectConfigFileAbPath%)
    Local l_abeClientInformation%, l_transformInfoInterface%, l_objectConfigFileAbPath%
    l_abeClientInformation = p_abeClientInformation
    l_transformInfoInterface = p_transformInfoInterface
    l_objectConfigFileAbPath = p_objectConfigFileAbPath
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoObjectConfigAndManipulatorFactoryBase__m_getInstance_2__pOO%(this%, p_abeClientInformation%, p_transformInfoInterface%)
    Local l_abeClientInformation%, l_transformInfoInterface%
    l_abeClientInformation = p_abeClientInformation
    l_transformInfoInterface = p_transformInfoInterface
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoObjectConfigAndManipulatorFactoryBase__m_getInstance_3__pOOO%(this%, p_abeClientInformation%, p_transformInfoInterface%, p_document%)
    Local l_abeClientInformation%, l_transformInfoInterface%, l_document%
    l_abeClientInformation = p_abeClientInformation
    l_transformInfoInterface = p_transformInfoInterface
    l_document = p_document
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

