; jpackage org.allbinary.logic.visual.transform.info.objectConfig.generator
; jclass TransformInfoObjectConfigGenerator extends Object implements TransformInfoObjectConfigGeneratorInterface
; jfield TransformInfoObjectConfigGenerator commonStrings
Global TransformInfoObjectConfigGenerator__sinit% = 0
Function TransformInfoObjectConfigGenerator__clinit%()
    If (TransformInfoObjectConfigGenerator__sinit <> 0) Then
        Return 0
    EndIf
    TransformInfoObjectConfigGenerator__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function TransformInfoObjectConfigGenerator__initFields%(this%)
    TransformInfoObjectConfigGenerator__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoObjectConfigGenerator__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return TransformInfoObjectConfigGenerator__initFields(this)
    Return 0
End Function
Function TransformInfoObjectConfigGenerator__new_0%()
    Local this%
    TransformInfoObjectConfigGenerator__clinit()
    this = jnew(jcid_TransformInfoObjectConfigGenerator, jsize_TransformInfoObjectConfigGenerator)
    TransformInfoObjectConfigGenerator__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformInfoObjectConfigGenerator__m_process_1__pS%(this%, p_input%)
    Local l_input%
    l_input = p_input
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

