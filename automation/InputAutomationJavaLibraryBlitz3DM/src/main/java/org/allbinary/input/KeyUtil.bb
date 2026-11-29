; jpackage org.allbinary.input
; jclass KeyUtil extends Object
Global KeyUtil__sinit% = 0
Function KeyUtil__clinit%()
    If (KeyUtil__sinit <> 0) Then
        Return 0
    EndIf
    KeyUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function KeyUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function KeyUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeyUtil__initFields(this)
    Return 0
    Return 0
End Function
Function KeyUtil__new_0%()
    Local this%
    KeyUtil__clinit()
    this = jnew(jcid_KeyUtil, jsize_KeyUtil)
    KeyUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function KeyUtil__s_isNormallyDisplayed_1__pI%(p_keyCode%)
    Local l_keyCode%, jcont_N65655%, jswitch_N65655%, jt_0%, jt_1%, jt_2%, jt_3%, jt_4%, jt_5%
    Local jt_6%, jt_7%, jt_8%, jt_9%, jt_10%, jt_11%, jt_12%, jt_13%, jt_14%, jt_15%, jt_16%
    Local jt_17%, jt_18%, jt_19%, jt_20%, jt_21%, jt_22%, jt_23%, jt_24%, jt_25%, jt_26%, jt_27%
    Local jt_28%, jt_29%, jt_30%, jt_31%, jt_32%, jt_33%, jt_34%, jt_35%, jt_36%, jt_37%, jt_38%
    Local jt_39%, jt_40%, jt_41%, jt_42%, jt_43%, jt_44%, jt_45%, jt_46%, jt_47%, jt_48%, jt_49%
    Local jt_50%, jt_51%, jt_52%, jt_53%, jt_54%, jt_55%, jt_56%, jt_57%, jt_58%, jt_59%, jt_60%
    KeyUtil__clinit()
    l_keyCode = p_keyCode
    jcont_N65655 = 0
    Repeat
        jswitch_N65655 = l_keyCode
        jt_0 = (jswitch_N65655 = AwtKeyEvent__sget_VK_SPACE())
        If Not jt_0 Then
            jt_0 = (jswitch_N65655 = AwtKeyEvent__sget_VK_COMMA())
        EndIf
        jt_1 = jt_0
        If Not jt_1 Then
            jt_1 = (jswitch_N65655 = AwtKeyEvent__sget_VK_MINUS())
        EndIf
        jt_2 = jt_1
        If Not jt_2 Then
            jt_2 = (jswitch_N65655 = AwtKeyEvent__sget_VK_PERIOD())
        EndIf
        jt_3 = jt_2
        If Not jt_3 Then
            jt_3 = (jswitch_N65655 = AwtKeyEvent__sget_VK_SLASH())
        EndIf
        jt_4 = jt_3
        If Not jt_4 Then
            jt_4 = (jswitch_N65655 = AwtKeyEvent__sget_VK_0())
        EndIf
        jt_5 = jt_4
        If Not jt_5 Then
            jt_5 = (jswitch_N65655 = AwtKeyEvent__sget_VK_1())
        EndIf
        jt_6 = jt_5
        If Not jt_6 Then
            jt_6 = (jswitch_N65655 = AwtKeyEvent__sget_VK_2())
        EndIf
        jt_7 = jt_6
        If Not jt_7 Then
            jt_7 = (jswitch_N65655 = AwtKeyEvent__sget_VK_3())
        EndIf
        jt_8 = jt_7
        If Not jt_8 Then
            jt_8 = (jswitch_N65655 = AwtKeyEvent__sget_VK_4())
        EndIf
        jt_9 = jt_8
        If Not jt_9 Then
            jt_9 = (jswitch_N65655 = AwtKeyEvent__sget_VK_5())
        EndIf
        jt_10 = jt_9
        If Not jt_10 Then
            jt_10 = (jswitch_N65655 = AwtKeyEvent__sget_VK_6())
        EndIf
        jt_11 = jt_10
        If Not jt_11 Then
            jt_11 = (jswitch_N65655 = AwtKeyEvent__sget_VK_7())
        EndIf
        jt_12 = jt_11
        If Not jt_12 Then
            jt_12 = (jswitch_N65655 = AwtKeyEvent__sget_VK_8())
        EndIf
        jt_13 = jt_12
        If Not jt_13 Then
            jt_13 = (jswitch_N65655 = AwtKeyEvent__sget_VK_9())
        EndIf
        jt_14 = jt_13
        If Not jt_14 Then
            jt_14 = (jswitch_N65655 = AwtKeyEvent__sget_VK_SEMICOLON())
        EndIf
        jt_15 = jt_14
        If Not jt_15 Then
            jt_15 = (jswitch_N65655 = AwtKeyEvent__sget_VK_EQUALS())
        EndIf
        jt_16 = jt_15
        If Not jt_16 Then
            jt_16 = (jswitch_N65655 = AwtKeyEvent__sget_VK_A())
        EndIf
        jt_17 = jt_16
        If Not jt_17 Then
            jt_17 = (jswitch_N65655 = AwtKeyEvent__sget_VK_B())
        EndIf
        jt_18 = jt_17
        If Not jt_18 Then
            jt_18 = (jswitch_N65655 = AwtKeyEvent__sget_VK_C())
        EndIf
        jt_19 = jt_18
        If Not jt_19 Then
            jt_19 = (jswitch_N65655 = AwtKeyEvent__sget_VK_D())
        EndIf
        jt_20 = jt_19
        If Not jt_20 Then
            jt_20 = (jswitch_N65655 = AwtKeyEvent__sget_VK_E())
        EndIf
        jt_21 = jt_20
        If Not jt_21 Then
            jt_21 = (jswitch_N65655 = AwtKeyEvent__sget_VK_F())
        EndIf
        jt_22 = jt_21
        If Not jt_22 Then
            jt_22 = (jswitch_N65655 = AwtKeyEvent__sget_VK_G())
        EndIf
        jt_23 = jt_22
        If Not jt_23 Then
            jt_23 = (jswitch_N65655 = AwtKeyEvent__sget_VK_H())
        EndIf
        jt_24 = jt_23
        If Not jt_24 Then
            jt_24 = (jswitch_N65655 = AwtKeyEvent__sget_VK_I())
        EndIf
        jt_25 = jt_24
        If Not jt_25 Then
            jt_25 = (jswitch_N65655 = AwtKeyEvent__sget_VK_J())
        EndIf
        jt_26 = jt_25
        If Not jt_26 Then
            jt_26 = (jswitch_N65655 = AwtKeyEvent__sget_VK_K())
        EndIf
        jt_27 = jt_26
        If Not jt_27 Then
            jt_27 = (jswitch_N65655 = AwtKeyEvent__sget_VK_L())
        EndIf
        jt_28 = jt_27
        If Not jt_28 Then
            jt_28 = (jswitch_N65655 = AwtKeyEvent__sget_VK_M())
        EndIf
        jt_29 = jt_28
        If Not jt_29 Then
            jt_29 = (jswitch_N65655 = AwtKeyEvent__sget_VK_N())
        EndIf
        jt_30 = jt_29
        If Not jt_30 Then
            jt_30 = (jswitch_N65655 = AwtKeyEvent__sget_VK_O())
        EndIf
        jt_31 = jt_30
        If Not jt_31 Then
            jt_31 = (jswitch_N65655 = AwtKeyEvent__sget_VK_P())
        EndIf
        jt_32 = jt_31
        If Not jt_32 Then
            jt_32 = (jswitch_N65655 = AwtKeyEvent__sget_VK_Q())
        EndIf
        jt_33 = jt_32
        If Not jt_33 Then
            jt_33 = (jswitch_N65655 = AwtKeyEvent__sget_VK_R())
        EndIf
        jt_34 = jt_33
        If Not jt_34 Then
            jt_34 = (jswitch_N65655 = AwtKeyEvent__sget_VK_S())
        EndIf
        jt_35 = jt_34
        If Not jt_35 Then
            jt_35 = (jswitch_N65655 = AwtKeyEvent__sget_VK_T())
        EndIf
        jt_36 = jt_35
        If Not jt_36 Then
            jt_36 = (jswitch_N65655 = AwtKeyEvent__sget_VK_U())
        EndIf
        jt_37 = jt_36
        If Not jt_37 Then
            jt_37 = (jswitch_N65655 = AwtKeyEvent__sget_VK_V())
        EndIf
        jt_38 = jt_37
        If Not jt_38 Then
            jt_38 = (jswitch_N65655 = AwtKeyEvent__sget_VK_W())
        EndIf
        jt_39 = jt_38
        If Not jt_39 Then
            jt_39 = (jswitch_N65655 = AwtKeyEvent__sget_VK_X())
        EndIf
        jt_40 = jt_39
        If Not jt_40 Then
            jt_40 = (jswitch_N65655 = AwtKeyEvent__sget_VK_Y())
        EndIf
        jt_41 = jt_40
        If Not jt_41 Then
            jt_41 = (jswitch_N65655 = AwtKeyEvent__sget_VK_Z())
        EndIf
        jt_42 = jt_41
        If Not jt_42 Then
            jt_42 = (jswitch_N65655 = AwtKeyEvent__sget_VK_OPEN_BRACKET())
        EndIf
        jt_43 = jt_42
        If Not jt_43 Then
            jt_43 = (jswitch_N65655 = AwtKeyEvent__sget_VK_BACK_SLASH())
        EndIf
        jt_44 = jt_43
        If Not jt_44 Then
            jt_44 = (jswitch_N65655 = AwtKeyEvent__sget_VK_CLOSE_BRACKET())
        EndIf
        jt_45 = jt_44
        If Not jt_45 Then
            jt_45 = (jswitch_N65655 = AwtKeyEvent__sget_VK_NUMPAD0())
        EndIf
        jt_46 = jt_45
        If Not jt_46 Then
            jt_46 = (jswitch_N65655 = AwtKeyEvent__sget_VK_NUMPAD1())
        EndIf
        jt_47 = jt_46
        If Not jt_47 Then
            jt_47 = (jswitch_N65655 = AwtKeyEvent__sget_VK_NUMPAD2())
        EndIf
        jt_48 = jt_47
        If Not jt_48 Then
            jt_48 = (jswitch_N65655 = AwtKeyEvent__sget_VK_NUMPAD3())
        EndIf
        jt_49 = jt_48
        If Not jt_49 Then
            jt_49 = (jswitch_N65655 = AwtKeyEvent__sget_VK_NUMPAD4())
        EndIf
        jt_50 = jt_49
        If Not jt_50 Then
            jt_50 = (jswitch_N65655 = AwtKeyEvent__sget_VK_NUMPAD5())
        EndIf
        jt_51 = jt_50
        If Not jt_51 Then
            jt_51 = (jswitch_N65655 = AwtKeyEvent__sget_VK_NUMPAD6())
        EndIf
        jt_52 = jt_51
        If Not jt_52 Then
            jt_52 = (jswitch_N65655 = AwtKeyEvent__sget_VK_NUMPAD7())
        EndIf
        jt_53 = jt_52
        If Not jt_53 Then
            jt_53 = (jswitch_N65655 = AwtKeyEvent__sget_VK_NUMPAD8())
        EndIf
        jt_54 = jt_53
        If Not jt_54 Then
            jt_54 = (jswitch_N65655 = AwtKeyEvent__sget_VK_NUMPAD9())
        EndIf
        jt_55 = jt_54
        If Not jt_55 Then
            jt_55 = (jswitch_N65655 = AwtKeyEvent__sget_VK_MULTIPLY())
        EndIf
        jt_56 = jt_55
        If Not jt_56 Then
            jt_56 = (jswitch_N65655 = AwtKeyEvent__sget_VK_ADD())
        EndIf
        jt_57 = jt_56
        If Not jt_57 Then
            jt_57 = (jswitch_N65655 = AwtKeyEvent__sget_VK_SEPARATER())
        EndIf
        jt_58 = jt_57
        If Not jt_58 Then
            jt_58 = (jswitch_N65655 = AwtKeyEvent__sget_VK_SUBTRACT())
        EndIf
        jt_59 = jt_58
        If Not jt_59 Then
            jt_59 = (jswitch_N65655 = AwtKeyEvent__sget_VK_DECIMAL())
        EndIf
        jt_60 = jt_59
        If Not jt_60 Then
            jt_60 = (jswitch_N65655 = AwtKeyEvent__sget_VK_DIVIDE())
        EndIf
        If jt_60 Then
            Return 1
        Else
            Return 0
        EndIf
        Exit
    Forever
    Return 0
    Return 0
End Function

