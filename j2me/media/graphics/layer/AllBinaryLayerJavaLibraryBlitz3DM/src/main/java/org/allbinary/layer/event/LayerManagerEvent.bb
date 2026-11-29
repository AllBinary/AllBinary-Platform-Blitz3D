; jpackage org.allbinary.layer.event
; jclass LayerManagerEvent extends AllBinaryEventObject
; jfield LayerManagerEvent layerInterface crud
Global LayerManagerEvent__sinit% = 0
Function LayerManagerEvent__clinit%()
    If (LayerManagerEvent__sinit <> 0) Then
        Return 0
    EndIf
    LayerManagerEvent__sinit = 1
    AllBinaryEventObject__clinit()
    Return 0
    Return 0
End Function
Function LayerManagerEvent__initFields%(this%)
    LayerManagerEvent__uset_layerInterface(this, AllBinaryLayer__sget_NULL_ALLBINARY_LAYER())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LayerManagerEvent__init_2%(this%, p_layerManager%, p_crud%)
    Local l_layerManager%, l_crud%
    l_layerManager = p_layerManager
    l_crud = p_crud
    AllBinaryEventObject__init_1(this, l_layerManager)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LayerManagerEvent__initFields(this)
    LayerManagerEvent__uset_crud(this, l_crud)
    Return 0
    Return 0
End Function
Function LayerManagerEvent__new_2%(p_layerManager%, p_crud%)
    Local this%
    LayerManagerEvent__clinit()
    this = jnew(jcid_LayerManagerEvent, jsize_LayerManagerEvent)
    LayerManagerEvent__init_2(this, p_layerManager, p_crud)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LayerManagerEvent__m_getLayerInterface_0%(this%)
    Return LayerManagerEvent__uget_layerInterface(this)
    Return 0
    Return 0
End Function
Function LayerManagerEvent__m_setLayerInterface_1__pO%(this%, p_layerInterface%)
    Local l_layerInterface%
    l_layerInterface = p_layerInterface
    LayerManagerEvent__uset_layerInterface(this, l_layerInterface)
    Return 0
    Return 0
End Function
Function LayerManagerEvent__m_toString_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_2233c09b32ef83ad))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_f53fc928687a8a73))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(jm_getLayerInterface_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_e518cd0f62d5b612))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, LayerManagerEvent__uget_crud(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_2233c09b32ef83ad "LayerManagerEvent: ~000A"
; jstr jls_e518cd0f62d5b612 "~000ACRUD: "
; jstr jls_f53fc928687a8a73 "LayerInterface: "

