; jpackage org.allbinary.animation
; jclass PathParser extends Object
Global PathParser__sinit% = 0
Function PathParser__clinit%()
    If (PathParser__sinit <> 0) Then
        Return 0
    EndIf
    PathParser__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function PathParser__initFields%(this%)
    Return 0
    Return 0
End Function
Function PathParser__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return PathParser__initFields(this)
    Return 0
End Function
Function PathParser__new_0%()
    Local this%
    PathParser__clinit()
    this = jnew(jcid_PathParser, jsize_PathParser)
    PathParser__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PathParser__s_tokenize_1__pS%(p_d%)
    Local l_d%, l_tokens%, l_sb%, l_i%, jfirst_N67749%, l_c%, l_res%
    PathParser__clinit()
    l_d = p_d
    l_tokens = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_sb = StringBuffer__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_i = 0
    jfirst_N67749 = 1
    Repeat
        If (Not jfirst_N67749) Then
            l_i = (l_i + 1)
        EndIf
        jfirst_N67749 = 0
        If (Not (l_i < jm_length_0(l_d))) Then
            Exit
        EndIf
        l_c = jm_charAt_1__hI(l_d, l_i)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (((((l_c = 32) Or (l_c = 44)) Or (l_c = 9)) Or (l_c = 10)) Or (l_c = 13)) Then
            If (jm_length_0(l_sb) > 0) Then
                jm_add_1__hS(l_tokens, jm_toString_0(l_sb))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setLength_1__hI(l_sb, 0)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        ElseIf ((((((((((l_c = 77) Or (l_c = 109)) Or (l_c = 76)) Or (l_c = 108)) Or (l_c = 86)) Or (l_c = 118)) Or (l_c = 67)) Or (l_c = 99)) Or (l_c = 90)) Or (l_c = 122)) Then
            If (jm_length_0(l_sb) > 0) Then
                jm_add_1__hS(l_tokens, jm_toString_0(l_sb))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setLength_1__hI(l_sb, 0)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            jm_add_1__hS(l_tokens, jr_strOfChar(l_c))
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jm_append_1(l_sb, jr_strOfChar(l_c))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_length_0(l_sb) > 0) Then
        jm_add_1__hS(l_tokens, jm_toString_0(l_sb))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_res = jr_newArray(jm_size_0(l_tokens))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_toArrayType_1__hA(l_tokens, l_res)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_res
    Return 0
    Return 0
End Function
Function PathParser__s_parsePath_4__pSAAI%(p_d%, p_outX%, p_outY%, p_maxPoints%)
    Local l_d%, l_outX%, l_outY%, l_maxPoints%, l_tokens%, jt_0%, l_count%, l_fixedPoint%, l_curX%
    Local l_curY%, l_startX%, l_startY%, l_idx%, jt_1%, jt_2%, l_tok%, l_cmd%, jt_3%, jt_4%
    Local jt_5%, l_x%, jt_6%, jt_7%, jt_8%, l_y%, jt_9%, jt_10%, jt_11%, jt_12%, jt_13%, jt_14%
    Local jt_15%, jt_16%, jt_17%, jt_18%, jt_19%, jt_20%, l_x1%, jt_21%, jt_22%, jt_23%, l_y1%
    Local jt_24%, jt_25%, jt_26%, l_x2%, jt_27%, jt_28%, jt_29%, l_y2%, jt_30%, jt_31%, jt_32%
    Local l_x3%, jt_33%, jt_34%, jt_35%, l_y3%, jt_36%, jt_37%, jt_38%, jt_39%, jt_40%, jt_41%
    Local jt_42%, jt_43%, jt_44%, jt_45%
    PathParser__clinit()
    l_d = p_d
    l_outX = p_outX
    l_outY = p_outY
    l_maxPoints = p_maxPoints
    l_tokens = PathParser__s_tokenize_1__hS(l_d)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = jr_newArray(1)
    jr_aput(jt_0, 0, 0)
    l_count = jt_0
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_fixedPoint = FixedPoint__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_curX = 0
    l_curY = 0
    l_startX = 0
    l_startY = 0
    l_idx = 0
    While (l_idx < jr_alen(l_tokens))
        jt_2 = l_tokens
        jt_1 = l_idx
        l_idx = l_idx + 1
        l_tok = jr_aget(jt_2, jt_1)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_cmd = jm_charAt_1__hI(l_tok, 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        If ((l_cmd = 77) Or (l_cmd = 109)) Then
            jt_5 = l_fixedPoint
            jt_4 = l_tokens
            jt_3 = l_idx
            l_idx = l_idx + 1
            l_x = jm_toFixed_1__hD(jt_5, Double__s_parseDouble_1__hS(jr_aget(jt_4, jt_3)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jt_8 = l_fixedPoint
            jt_7 = l_tokens
            jt_6 = l_idx
            l_idx = l_idx + 1
            l_y = jm_toFixed_1__hD(jt_8, Double__s_parseDouble_1__hS(jr_aget(jt_7, jt_6)))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_cmd = 109) Then
                l_x = (l_x + l_curX)
                l_y = (l_y + l_curY)
            EndIf
            l_curX = l_x
            l_curY = l_y
            l_startX = l_x
            l_startY = l_y
            jr_aset(l_outX, jr_aget(l_count, 0), l_curX)
            If (jexc <> 0) Then
                Exit
            EndIf
            jr_aset(l_outY, jr_aget(l_count, 0), l_curY)
            If (jexc <> 0) Then
                Exit
            EndIf
            jr_aset(l_count, 0, (jr_aget(l_count, 0) + 1))
            If (jexc <> 0) Then
                Exit
            EndIf
        ElseIf ((l_cmd = 76) Or (l_cmd = 108)) Then
            jt_11 = l_fixedPoint
            jt_10 = l_tokens
            jt_9 = l_idx
            l_idx = l_idx + 1
            l_x = jm_toFixed_1__hD(jt_11, Double__s_parseDouble_1__hS(jr_aget(jt_10, jt_9)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jt_14 = l_fixedPoint
            jt_13 = l_tokens
            jt_12 = l_idx
            l_idx = l_idx + 1
            l_y = jm_toFixed_1__hD(jt_14, Double__s_parseDouble_1__hS(jr_aget(jt_13, jt_12)))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_cmd = 108) Then
                l_x = (l_x + l_curX)
                l_y = (l_y + l_curY)
            EndIf
            l_curX = l_x
            l_curY = l_y
            jr_aset(l_outX, jr_aget(l_count, 0), l_curX)
            If (jexc <> 0) Then
                Exit
            EndIf
            jr_aset(l_outY, jr_aget(l_count, 0), l_curY)
            If (jexc <> 0) Then
                Exit
            EndIf
            jr_aset(l_count, 0, (jr_aget(l_count, 0) + 1))
            If (jexc <> 0) Then
                Exit
            EndIf
        ElseIf ((l_cmd = 86) Or (l_cmd = 118)) Then
            jt_17 = l_fixedPoint
            jt_16 = l_tokens
            jt_15 = l_idx
            l_idx = l_idx + 1
            l_y = jm_toFixed_1__hD(jt_17, Double__s_parseDouble_1__hS(jr_aget(jt_16, jt_15)))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_cmd = 118) Then
                l_y = (l_y + l_curY)
            EndIf
            l_curY = l_y
            jr_aset(l_outX, jr_aget(l_count, 0), l_curX)
            If (jexc <> 0) Then
                Exit
            EndIf
            jr_aset(l_outY, jr_aget(l_count, 0), l_curY)
            If (jexc <> 0) Then
                Exit
            EndIf
            jr_aset(l_count, 0, (jr_aget(l_count, 0) + 1))
            If (jexc <> 0) Then
                Exit
            EndIf
        ElseIf ((l_cmd = 67) Or (l_cmd = 99)) Then
            jt_20 = l_fixedPoint
            jt_19 = l_tokens
            jt_18 = l_idx
            l_idx = l_idx + 1
            l_x1 = jm_toFixed_1__hD(jt_20, Double__s_parseDouble_1__hS(jr_aget(jt_19, jt_18)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jt_23 = l_fixedPoint
            jt_22 = l_tokens
            jt_21 = l_idx
            l_idx = l_idx + 1
            l_y1 = jm_toFixed_1__hD(jt_23, Double__s_parseDouble_1__hS(jr_aget(jt_22, jt_21)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jt_26 = l_fixedPoint
            jt_25 = l_tokens
            jt_24 = l_idx
            l_idx = l_idx + 1
            l_x2 = jm_toFixed_1__hD(jt_26, Double__s_parseDouble_1__hS(jr_aget(jt_25, jt_24)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jt_29 = l_fixedPoint
            jt_28 = l_tokens
            jt_27 = l_idx
            l_idx = l_idx + 1
            l_y2 = jm_toFixed_1__hD(jt_29, Double__s_parseDouble_1__hS(jr_aget(jt_28, jt_27)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jt_32 = l_fixedPoint
            jt_31 = l_tokens
            jt_30 = l_idx
            l_idx = l_idx + 1
            l_x3 = jm_toFixed_1__hD(jt_32, Double__s_parseDouble_1__hS(jr_aget(jt_31, jt_30)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jt_35 = l_fixedPoint
            jt_34 = l_tokens
            jt_33 = l_idx
            l_idx = l_idx + 1
            l_y3 = jm_toFixed_1__hD(jt_35, Double__s_parseDouble_1__hS(jr_aget(jt_34, jt_33)))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_cmd = 99) Then
                l_x1 = (l_x1 + l_curX)
                l_y1 = (l_y1 + l_curY)
                l_x2 = (l_x2 + l_curX)
                l_y2 = (l_y2 + l_curY)
                l_x3 = (l_x3 + l_curX)
                l_y3 = (l_y3 + l_curY)
            EndIf
            jm_flattenCubicBezier_12__hIIIIIIIIAAAI(PGUtil__s_getInstance_0(), l_curX, l_curY, l_x1, l_y1, l_x2, l_y2, l_x3, l_y3, l_outX, l_outY, l_count, l_maxPoints)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_curX = l_x3
            l_curY = l_y3
        ElseIf ((l_cmd = 90) Or (l_cmd = 122)) Then
            l_curX = l_startX
            l_curY = l_startY
            jr_aset(l_outX, jr_aget(l_count, 0), l_curX)
            If (jexc <> 0) Then
                Exit
            EndIf
            jr_aset(l_outY, jr_aget(l_count, 0), l_curY)
            If (jexc <> 0) Then
                Exit
            EndIf
            jr_aset(l_count, 0, (jr_aget(l_count, 0) + 1))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Repeat
            jt_36 = (l_idx < jr_alen(l_tokens))
            If jt_36 Then
                jt_36 = (PathParser__s_isCommand_1__hS(jr_aget(l_tokens, l_idx)) = 0)
            EndIf
            If Not jt_36 Then Exit
            If ((((l_cmd = 77) Or (l_cmd = 109)) Or (l_cmd = 76)) Or (l_cmd = 108)) Then
                jt_39 = l_fixedPoint
                jt_38 = l_tokens
                jt_37 = l_idx
                l_idx = l_idx + 1
                l_x = jm_toFixed_1__hD(jt_39, Double__s_parseDouble_1__hS(jr_aget(jt_38, jt_37)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jt_42 = l_fixedPoint
                jt_41 = l_tokens
                jt_40 = l_idx
                l_idx = l_idx + 1
                l_y = jm_toFixed_1__hD(jt_42, Double__s_parseDouble_1__hS(jr_aget(jt_41, jt_40)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                If ((l_cmd = 109) Or (l_cmd = 108)) Then
                    l_x = (l_x + l_curX)
                    l_y = (l_y + l_curY)
                EndIf
                l_curX = l_x
                l_curY = l_y
                jr_aset(l_outX, jr_aget(l_count, 0), l_curX)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jr_aset(l_outY, jr_aget(l_count, 0), l_curY)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jr_aset(l_count, 0, (jr_aget(l_count, 0) + 1))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf ((l_cmd = 86) Or (l_cmd = 118)) Then
                jt_45 = l_fixedPoint
                jt_44 = l_tokens
                jt_43 = l_idx
                l_idx = l_idx + 1
                l_y = jm_toFixed_1__hD(jt_45, Double__s_parseDouble_1__hS(jr_aget(jt_44, jt_43)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (l_cmd = 118) Then
                    l_y = (l_y + l_curY)
                EndIf
                l_curY = l_y
                jr_aset(l_outX, jr_aget(l_count, 0), l_curX)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jr_aset(l_outY, jr_aget(l_count, 0), l_curY)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jr_aset(l_count, 0, (jr_aget(l_count, 0) + 1))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
    Wend
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jr_aget(l_count, 0)
    Return 0
    Return 0
End Function
Function PathParser__s_isCommand_1__pS%(p_tok%)
    Local l_tok%, l_c%
    PathParser__clinit()
    l_tok = p_tok
    l_c = jm_charAt_1__hI(l_tok, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return (String__m_indexOfChar_1(jr_str(jls_962e713de0e93922), l_c) >= 0)
    Return 0
    Return 0
End Function
; jstr jls_962e713de0e93922 "MmLlVvCcZz"

