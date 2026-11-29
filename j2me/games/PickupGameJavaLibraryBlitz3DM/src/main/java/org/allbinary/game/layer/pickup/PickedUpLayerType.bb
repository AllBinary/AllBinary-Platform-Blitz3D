; jpackage org.allbinary.game.layer.pickup
; jclass PickedUpLayerType extends Object
; jfield PickedUpLayerType name
Global PickedUpLayerType__sinit% = 0
Function PickedUpLayerType__clinit%()
    If (PickedUpLayerType__sinit <> 0) Then
        Return 0
    EndIf
    PickedUpLayerType__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function PickedUpLayerType__initFields%(this%)
    Return 0
    Return 0
End Function
Function PickedUpLayerType__init_1%(this%, p_name%)
    Local l_name%
    l_name = p_name
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PickedUpLayerType__initFields(this)
    PickedUpLayerType__uset_name(this, l_name)
    Return 0
    Return 0
End Function
Function PickedUpLayerType__new_1%(p_name%)
    Local this%
    PickedUpLayerType__clinit()
    this = jnew(jcid_PickedUpLayerType, jsize_PickedUpLayerType)
    PickedUpLayerType__init_1(this, p_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PickedUpLayerType__m_toString_0%(this%)
    Return PickedUpLayerType__uget_name(this)
    Return 0
    Return 0
End Function

