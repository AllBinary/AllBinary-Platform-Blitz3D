; jpackage org.allbinary.game.layer
; jclass LayerCaptionResources extends Object
; jfield LayerCaptionResources RESOURCE
Global LayerCaptionResources__sinit% = 0
Global LayerCaptionResources__sv_instance% = 0
Function LayerCaptionResources__sget_instance%()
    LayerCaptionResources__clinit()
    Return LayerCaptionResources__sv_instance
    Return 0
End Function
Function LayerCaptionResources__sset_instance%(v%)
    LayerCaptionResources__clinit()
    LayerCaptionResources__sv_instance = v
    Return v
    Return 0
End Function
Function LayerCaptionResources__clinit%()
    If (LayerCaptionResources__sinit <> 0) Then
        Return 0
    EndIf
    LayerCaptionResources__sinit = 1
    Object__clinit()
    LayerCaptionResources__sv_instance = LayerCaptionResources__new_0()
    Return 0
    Return 0
End Function
Function LayerCaptionResources__initFields%(this%)
    LayerCaptionResources__uset_RESOURCE(this, jr_str(jls_b2b1258254a92628))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LayerCaptionResources__s_getInstance_0%()
    LayerCaptionResources__clinit()
    Return LayerCaptionResources__sget_instance()
    Return 0
    Return 0
End Function
Function LayerCaptionResources__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LayerCaptionResources__initFields(this)
    Return 0
    Return 0
End Function
Function LayerCaptionResources__new_0%()
    Local this%
    LayerCaptionResources__clinit()
    this = jnew(jcid_LayerCaptionResources, jsize_LayerCaptionResources)
    LayerCaptionResources__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_b2b1258254a92628 "/unit_message_bubbled_box.png"

