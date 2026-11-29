; jpackage org.allbinary.layer
; jclass AllBinaryLayerFactory extends Object implements AllBinaryLayerFactoryInterface
; jfield AllBinaryLayerFactory rectangle
Global AllBinaryLayerFactory__sinit% = 0
Function AllBinaryLayerFactory__clinit%()
    If (AllBinaryLayerFactory__sinit <> 0) Then
        Return 0
    EndIf
    AllBinaryLayerFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function AllBinaryLayerFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function AllBinaryLayerFactory__init_1%(this%, p_rectangle%)
    Local l_rectangle%
    l_rectangle = p_rectangle
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryLayerFactory__initFields(this)
    AllBinaryLayerFactory__uset_rectangle(this, l_rectangle)
    Return 0
    Return 0
End Function
Function AllBinaryLayerFactory__new_1%(p_rectangle%)
    Local this%
    AllBinaryLayerFactory__clinit()
    this = jnew(jcid_AllBinaryLayerFactory, jsize_AllBinaryLayerFactory)
    AllBinaryLayerFactory__init_1(this, p_rectangle)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AllBinaryLayerFactory__m_getInstance_0%(this%)
    Return AllBinaryLayer__new_3(jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), AllBinaryLayerFactory__uget_rectangle(this), ViewPosition__s_getInstanceD_0())
    Return 0
    Return 0
End Function

