; jpackage org.allbinary.graphics.j2me.workarea.tools
; jclass MouseStrings extends Object
; jfield MouseStrings MOUSE_PRESSED MOUSE_RELEASED MOUSE_CLICKED MOUSE_DRAGGED MOUSE_MOVED MOUSE_PRESSED_LABEL MOUSE_RELEASED_LABEL MOUSE_CLICKED_LABEL MOUSE_DRAGGED_LABEL MOUSE_MOVED_LABEL
Global MouseStrings__sinit% = 0
Global MouseStrings__sv_instance% = 0
Function MouseStrings__sget_instance%()
    MouseStrings__clinit()
    Return MouseStrings__sv_instance
    Return 0
End Function
Function MouseStrings__sset_instance%(v%)
    MouseStrings__clinit()
    MouseStrings__sv_instance = v
    Return v
    Return 0
End Function
Function MouseStrings__clinit%()
    If (MouseStrings__sinit <> 0) Then
        Return 0
    EndIf
    MouseStrings__sinit = 1
    Object__clinit()
    MouseStrings__sv_instance = MouseStrings__new_0()
    Return 0
    Return 0
End Function
Function MouseStrings__initFields%(this%)
    MouseStrings__uset_MOUSE_PRESSED(this, jr_str(jls_eddd4f2e8d3ed745))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MouseStrings__uset_MOUSE_RELEASED(this, jr_str(jls_db6d211a59c807b0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MouseStrings__uset_MOUSE_CLICKED(this, jr_str(jls_c613ee0e8fbf6a06))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MouseStrings__uset_MOUSE_DRAGGED(this, jr_str(jls_97c2e3220f357632))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MouseStrings__uset_MOUSE_MOVED(this, jr_str(jls_2b4ac83c9b6710eb))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MouseStrings__uset_MOUSE_PRESSED_LABEL(this, jr_concat(jr_str(jls_0c727a782f5704f3), jgetf_COLON_SEP(CommonSeps__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MouseStrings__uset_MOUSE_RELEASED_LABEL(this, jr_concat(jr_str(jls_33bd071d891ee2f9), jgetf_COLON_SEP(CommonSeps__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MouseStrings__uset_MOUSE_CLICKED_LABEL(this, jr_concat(jr_str(jls_9ff1a80c13bdc71d), jgetf_COLON_SEP(CommonSeps__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MouseStrings__uset_MOUSE_DRAGGED_LABEL(this, jr_concat(jr_str(jls_baa6ee401a035515), jgetf_COLON_SEP(CommonSeps__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MouseStrings__uset_MOUSE_MOVED_LABEL(this, jr_concat(jr_str(jls_c2770ad109c8063c), jgetf_COLON_SEP(CommonSeps__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MouseStrings__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return MouseStrings__initFields(this)
    Return 0
End Function
Function MouseStrings__new_0%()
    Local this%
    MouseStrings__clinit()
    this = jnew(jcid_MouseStrings, jsize_MouseStrings)
    MouseStrings__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MouseStrings__s_getInstance_0%()
    MouseStrings__clinit()
    Return MouseStrings__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_0c727a782f5704f3 "MousePressed"
; jstr jls_2b4ac83c9b6710eb "mouseMoved"
; jstr jls_33bd071d891ee2f9 "MouseReleased"
; jstr jls_97c2e3220f357632 "mouseDragged"
; jstr jls_9ff1a80c13bdc71d "MouseClicked"
; jstr jls_baa6ee401a035515 "MouseDragged"
; jstr jls_c2770ad109c8063c "MouseMoved"
; jstr jls_c613ee0e8fbf6a06 "mouseClicked"
; jstr jls_db6d211a59c807b0 "mouseReleased"
; jstr jls_eddd4f2e8d3ed745 "mousePressed"

