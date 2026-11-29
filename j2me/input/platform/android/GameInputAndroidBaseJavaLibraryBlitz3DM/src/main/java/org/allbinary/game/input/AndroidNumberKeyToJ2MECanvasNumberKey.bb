; jpackage org.allbinary.game.input
; jclass AndroidNumberKeyToJ2MECanvasNumberKey extends Object
Global AndroidNumberKeyToJ2MECanvasNumberKey__sinit% = 0
Global AndroidNumberKeyToJ2MECanvasNumberKey__sv_androidtoJavaMicroEditionKeyMap% = 0
Function AndroidNumberKeyToJ2MECanvasNumberKey__sget_androidtoJavaMicroEditionKeyMap%()
    AndroidNumberKeyToJ2MECanvasNumberKey__clinit()
    Return AndroidNumberKeyToJ2MECanvasNumberKey__sv_androidtoJavaMicroEditionKeyMap
    Return 0
End Function
Function AndroidNumberKeyToJ2MECanvasNumberKey__sset_androidtoJavaMicroEditionKeyMap%(v%)
    AndroidNumberKeyToJ2MECanvasNumberKey__clinit()
    AndroidNumberKeyToJ2MECanvasNumberKey__sv_androidtoJavaMicroEditionKeyMap = v
    Return v
    Return 0
End Function
Function AndroidNumberKeyToJ2MECanvasNumberKey__clinit%()
    If (AndroidNumberKeyToJ2MECanvasNumberKey__sinit <> 0) Then
        Return 0
    EndIf
    AndroidNumberKeyToJ2MECanvasNumberKey__sinit = 1
    Object__clinit()
    AndroidNumberKeyToJ2MECanvasNumberKey__sv_androidtoJavaMicroEditionKeyMap = jr_newArray(17)
    Return 0
    Return 0
End Function
Function AndroidNumberKeyToJ2MECanvasNumberKey__initFields%(this%)
    Return 0
    Return 0
End Function
Function AndroidNumberKeyToJ2MECanvasNumberKey__s_init_0%()
    AndroidNumberKeyToJ2MECanvasNumberKey__clinit()
    jr_aset(AndroidNumberKeyToJ2MECanvasNumberKey__sget_androidtoJavaMicroEditionKeyMap(), KeyEvent__sget_KEYCODE_0(), Canvas__sget_KEY_NUM0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(AndroidNumberKeyToJ2MECanvasNumberKey__sget_androidtoJavaMicroEditionKeyMap(), KeyEvent__sget_KEYCODE_1(), Canvas__sget_KEY_NUM1())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(AndroidNumberKeyToJ2MECanvasNumberKey__sget_androidtoJavaMicroEditionKeyMap(), KeyEvent__sget_KEYCODE_2(), Canvas__sget_KEY_NUM2())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(AndroidNumberKeyToJ2MECanvasNumberKey__sget_androidtoJavaMicroEditionKeyMap(), KeyEvent__sget_KEYCODE_3(), Canvas__sget_KEY_NUM3())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(AndroidNumberKeyToJ2MECanvasNumberKey__sget_androidtoJavaMicroEditionKeyMap(), KeyEvent__sget_KEYCODE_4(), Canvas__sget_KEY_NUM4())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(AndroidNumberKeyToJ2MECanvasNumberKey__sget_androidtoJavaMicroEditionKeyMap(), KeyEvent__sget_KEYCODE_5(), Canvas__sget_KEY_NUM5())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(AndroidNumberKeyToJ2MECanvasNumberKey__sget_androidtoJavaMicroEditionKeyMap(), KeyEvent__sget_KEYCODE_6(), Canvas__sget_KEY_NUM6())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(AndroidNumberKeyToJ2MECanvasNumberKey__sget_androidtoJavaMicroEditionKeyMap(), KeyEvent__sget_KEYCODE_7(), Canvas__sget_KEY_NUM7())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(AndroidNumberKeyToJ2MECanvasNumberKey__sget_androidtoJavaMicroEditionKeyMap(), KeyEvent__sget_KEYCODE_8(), Canvas__sget_KEY_NUM8())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(AndroidNumberKeyToJ2MECanvasNumberKey__sget_androidtoJavaMicroEditionKeyMap(), KeyEvent__sget_KEYCODE_9(), Canvas__sget_KEY_NUM9())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AndroidNumberKeyToJ2MECanvasNumberKey__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidNumberKeyToJ2MECanvasNumberKey__initFields(this)
    Return 0
    Return 0
End Function
Function AndroidNumberKeyToJ2MECanvasNumberKey__new_0%()
    Local this%
    AndroidNumberKeyToJ2MECanvasNumberKey__clinit()
    this = jnew(jcid_AndroidNumberKeyToJ2MECanvasNumberKey, jsize_AndroidNumberKeyToJ2MECanvasNumberKey)
    AndroidNumberKeyToJ2MECanvasNumberKey__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AndroidNumberKeyToJ2MECanvasNumberKey__s_getKey_1__pI%(p_key%)
    Local l_key%, l_value%
    AndroidNumberKeyToJ2MECanvasNumberKey__clinit()
    l_key = p_key
    If (l_key < jr_alen(AndroidNumberKeyToJ2MECanvasNumberKey__sget_androidtoJavaMicroEditionKeyMap())) Then
        l_value = jr_aget(AndroidNumberKeyToJ2MECanvasNumberKey__sget_androidtoJavaMicroEditionKeyMap(), l_key)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_value <> 0) Then
            Return l_value
        EndIf
    EndIf
    Return l_key
    Return 0
    Return 0
End Function

