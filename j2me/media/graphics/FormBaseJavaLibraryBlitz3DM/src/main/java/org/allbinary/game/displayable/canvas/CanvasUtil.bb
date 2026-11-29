; jpackage org.allbinary.game.displayable.canvas
; jclass CanvasUtil extends Object
Global CanvasUtil__sinit% = 0
Function CanvasUtil__clinit%()
    If (CanvasUtil__sinit <> 0) Then
        Return 0
    EndIf
    CanvasUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function CanvasUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function CanvasUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasUtil__initFields(this)
    Return 0
    Return 0
End Function
Function CanvasUtil__new_0%()
    Local this%
    CanvasUtil__clinit()
    this = jnew(jcid_CanvasUtil, jsize_CanvasUtil)
    CanvasUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CanvasUtil__s_getKeyName_1__pI%(p_key%)
    Local l_key%, l_commonPhoneStrings%
    CanvasUtil__clinit()
    l_key = p_key
    l_commonPhoneStrings = CommonPhoneStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_key = Canvas__sget_UP()) Then
        Return jgetf_UP(l_commonPhoneStrings)
    ElseIf (l_key = Canvas__sget_DOWN()) Then
        Return jgetf_DOWN(l_commonPhoneStrings)
    ElseIf (l_key = Canvas__sget_RIGHT()) Then
        Return jgetf_RIGHT(l_commonPhoneStrings)
    ElseIf (l_key = Canvas__sget_LEFT()) Then
        Return jgetf_LEFT(l_commonPhoneStrings)
    ElseIf (l_key = Canvas__sget_FIRE()) Then
        Return jgetf_FIRE(l_commonPhoneStrings)
    EndIf
    Return jr_str(jls_5bb626be4517b525)
    Return 0
    Return 0
End Function
; jstr jls_5bb626be4517b525 "UNKNOWN KEY"

