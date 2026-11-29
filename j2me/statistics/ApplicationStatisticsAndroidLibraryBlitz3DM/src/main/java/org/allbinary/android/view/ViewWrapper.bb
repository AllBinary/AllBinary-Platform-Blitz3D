; jpackage org.allbinary.android.view
; jclass ViewWrapper extends BaseViewWrapper
; jfield ViewWrapper view
Global ViewWrapper__sinit% = 0
Function ViewWrapper__clinit%()
    If (ViewWrapper__sinit <> 0) Then
        Return 0
    EndIf
    ViewWrapper__sinit = 1
    BaseViewWrapper__clinit()
    Return 0
    Return 0
End Function
Function ViewWrapper__initFields%(this%)
    Return 0
    Return 0
End Function
Function ViewWrapper__init_1%(this%, p_view%)
    Local l_view%
    l_view = p_view
    BaseViewWrapper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ViewWrapper__initFields(this)
    ViewWrapper__uset_view(this, l_view)
    Return 0
    Return 0
End Function
Function ViewWrapper__new_1%(p_view%)
    Local this%
    ViewWrapper__clinit()
    this = jnew(jcid_ViewWrapper, jsize_ViewWrapper)
    ViewWrapper__init_1(this, p_view)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ViewWrapper__m_invalidate_0%(this%)
    jm_invalidate_0(ViewWrapper__uget_view(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ViewWrapper__m_postInvalidate_0%(this%)
    jm_postInvalidate_0(ViewWrapper__uget_view(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

