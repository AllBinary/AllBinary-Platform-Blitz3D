; jpackage org.allbinary.graphics.displayable.screen
; jclass AboutPaintableFactory extends Object
; jfield AboutPaintableFactory paintableArray
Global AboutPaintableFactory__sinit% = 0
Global AboutPaintableFactory__sv_instance% = 0
Function AboutPaintableFactory__sget_instance%()
    AboutPaintableFactory__clinit()
    Return AboutPaintableFactory__sv_instance
    Return 0
End Function
Function AboutPaintableFactory__sset_instance%(v%)
    AboutPaintableFactory__clinit()
    AboutPaintableFactory__sv_instance = v
    Return v
    Return 0
End Function
Function AboutPaintableFactory__clinit%()
    If (AboutPaintableFactory__sinit <> 0) Then
        Return 0
    EndIf
    AboutPaintableFactory__sinit = 1
    Object__clinit()
    AboutPaintableFactory__sv_instance = AboutPaintableFactory__new_0()
    Return 0
    Return 0
End Function
Function AboutPaintableFactory__initFields%(this%)
    Local jt_0%, jt_1%
    jt_1 = this
    jt_0 = jr_newArray(1)
    jr_aput(jt_0, 0, NullPaintable__s_getInstance_0())
    AboutPaintableFactory__uset_paintableArray(jt_1, jt_0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AboutPaintableFactory__s_getInstance_0%()
    AboutPaintableFactory__clinit()
    Return AboutPaintableFactory__sget_instance()
    Return 0
    Return 0
End Function
Function AboutPaintableFactory__init_0%(this%)
    Local jt_0%, l_INFO%, jt_1%, l_DEVELOPERS%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AboutPaintableFactory__initFields(this)
    jt_0 = jr_newArray(5)
    jr_aput(jt_0, 0, jr_str(jls_6e0960e738596d90))
    jr_aput(jt_0, 1, jr_str(jls_d831636c5ca9282e))
    jr_aput(jt_0, 2, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    jr_aput(jt_0, 3, jr_str(jls_c2cdf66eacde896c))
    jr_aput(jt_0, 4, jr_str(jls_3e946c0f3cdf6e74))
    l_INFO = jt_0
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_1 = jr_newArray(2)
    jr_aput(jt_1, 0, jr_str(jls_3cc1e2f1eb715649))
    jr_aput(jt_1, 1, jr_str(jls_f46b5a29667d9239))
    l_DEVELOPERS = jt_1
    AboutPaintableFactory__uset_paintableArray(this, jm_getPaintableArrayInstance_0(AboutPaintable__s_getInstance_2__hAA(l_INFO, l_DEVELOPERS)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AboutPaintableFactory__new_0%()
    Local this%
    AboutPaintableFactory__clinit()
    this = jnew(jcid_AboutPaintableFactory, jsize_AboutPaintableFactory)
    AboutPaintableFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_3cc1e2f1eb715649 "Developed By:"
; jstr jls_3e946c0f3cdf6e74 "support@allbinary.com"
; jstr jls_6e0960e738596d90 "Built with the"
; jstr jls_c2cdf66eacde896c "Comments or Questions:"
; jstr jls_d831636c5ca9282e "AllBinary Platform"
; jstr jls_f46b5a29667d9239 "Travis Berthelot"

