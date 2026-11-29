; jpackage org.allbinary.android.view
; jclass BaseViewWrapper extends Object
Global BaseViewWrapper__sinit% = 0
Global BaseViewWrapper__sv_NULL_VIEW_WRAPPER% = 0
Function BaseViewWrapper__sget_NULL_VIEW_WRAPPER%()
    BaseViewWrapper__clinit()
    Return BaseViewWrapper__sv_NULL_VIEW_WRAPPER
    Return 0
End Function
Function BaseViewWrapper__sset_NULL_VIEW_WRAPPER%(v%)
    BaseViewWrapper__clinit()
    BaseViewWrapper__sv_NULL_VIEW_WRAPPER = v
    Return v
    Return 0
End Function
Function BaseViewWrapper__clinit%()
    If (BaseViewWrapper__sinit <> 0) Then
        Return 0
    EndIf
    BaseViewWrapper__sinit = 1
    Object__clinit()
    BaseViewWrapper__sv_NULL_VIEW_WRAPPER = BaseViewWrapper__new_0()
    Return 0
    Return 0
End Function
Function BaseViewWrapper__initFields%(this%)
    Return 0
    Return 0
End Function
Function BaseViewWrapper__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return BaseViewWrapper__initFields(this)
    Return 0
End Function
Function BaseViewWrapper__new_0%()
    Local this%
    BaseViewWrapper__clinit()
    this = jnew(jcid_BaseViewWrapper, jsize_BaseViewWrapper)
    BaseViewWrapper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BaseViewWrapper__m_invalidate_0%(this%)
    Return 0
    Return 0
End Function
Function BaseViewWrapper__m_postInvalidate_0%(this%)
    Return 0
    Return 0
End Function

