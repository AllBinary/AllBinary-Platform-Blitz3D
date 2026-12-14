; jpackage org.allbinary.graphics.draw
; jclass DrawStringUtil extends Object
; jfield DrawStringUtil EMPTY_STRING anchor
Global DrawStringUtil__sinit% = 0
Global DrawStringUtil__sv_instance% = 0
Function DrawStringUtil__sget_instance%()
    DrawStringUtil__clinit()
    Return DrawStringUtil__sv_instance
    Return 0
End Function
Function DrawStringUtil__sset_instance%(v%)
    DrawStringUtil__clinit()
    DrawStringUtil__sv_instance = v
    Return v
    Return 0
End Function
Function DrawStringUtil__clinit%()
    If (DrawStringUtil__sinit <> 0) Then
        Return 0
    EndIf
    DrawStringUtil__sinit = 1
    Object__clinit()
    DrawStringUtil__sv_instance = DrawStringUtil__new_0()
    Return 0
    Return 0
End Function
Function DrawStringUtil__initFields%(this%)
    DrawStringUtil__uset_EMPTY_STRING(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DrawStringUtil__uset_anchor(this, Anchor__sget_TOP_LEFT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DrawStringUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return DrawStringUtil__initFields(this)
    Return 0
End Function
Function DrawStringUtil__new_0%()
    Local this%
    DrawStringUtil__clinit()
    this = jnew(jcid_DrawStringUtil, jsize_DrawStringUtil)
    DrawStringUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DrawStringUtil__s_getInstance_0%()
    DrawStringUtil__clinit()
    Return DrawStringUtil__sget_instance()
    Return 0
    Return 0
End Function
Function DrawStringUtil__m_drawCenterString_6__pOSIIII%(this%, p_graphics%, p_string%, p_offset%, p_length%, p_x%, p_y%)
    Local l_graphics%, l_string%, l_offset%, l_length%, l_x%, l_y%, l_width%, jt_0%, l_e%
    l_graphics = p_graphics
    l_string = p_string
    l_offset = p_offset
    l_length = p_length
    l_x = p_x
    l_y = p_y
    l_width = (jishr(jm_substringWidth_3__hSII(jm_getFont_0(l_graphics), l_string, l_offset, l_length), 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        jm_drawSubstring_6__hSIIIII(l_graphics, l_string, l_offset, l_length, (l_x - l_width), l_y, DrawStringUtil__uget_anchor(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        PreLogUtil__s_put_3__hSOS(jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_920b9fb0d9d09e87)), jm_length_0(l_string)), jr_str(jls_7705acd2d1fa08e7)), l_offset), jr_str(jls_252ede954036a357)), l_length)), this, jr_str(jls_f23058bb2f7659d0))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DrawStringUtil__m_drawCenterStrings_6__pOAIIII%(this%, p_graphics%, p_stringArray%, p_maxWidth%, p_charHeight%, p_x%, p_y%)
    Local l_graphics%, l_stringArray%, l_maxWidth%, l_charHeight%, l_x%, l_y%, l_extraLines%
    Local l_index%, jfirst_N69122%, l_string%, l_width%, l_minTotalLines%, l_linePortion%, l_offset%
    Local l_currentLength%, l_size%, jt_0%, jt_1%, jt_2%, jt_3%, jt_4%, jt_5%, jt_6%, jt_7%
    Local jt_8%, jt_9%
    l_graphics = p_graphics
    l_stringArray = p_stringArray
    l_maxWidth = p_maxWidth
    l_charHeight = p_charHeight
    l_x = p_x
    l_y = p_y
    l_extraLines = 0
    l_index = 0
    jfirst_N69122 = 1
    Repeat
        If (Not jfirst_N69122) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N69122 = 0
        If (Not (l_index < jr_alen(l_stringArray))) Then
            Exit
        EndIf
        l_string = jr_aget(l_stringArray, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_string <> DrawStringUtil__uget_EMPTY_STRING(this)) Then
            l_width = jm_stringWidth_1__hS(jm_getFont_0(l_graphics), l_string)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_minTotalLines = 1
            If (l_width > l_maxWidth) Then
                l_minTotalLines = ((jidiv(l_width, l_maxWidth)) + 1)
            EndIf
            l_linePortion = jidiv(jm_length_0(l_string), l_minTotalLines)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_offset = 0
            l_currentLength = l_linePortion
            l_size = jm_length_0(l_string)
            If (jexc <> 0) Then
                Exit
            EndIf
            While (l_offset < l_size)
                If ((l_offset + l_currentLength) > l_size) Then
                    l_currentLength = (l_size - l_offset)
                EndIf
                If ((l_offset + l_currentLength) <> l_size) Then
                    Repeat
                        jt_0 = (l_currentLength > 0)
                        If jt_0 Then
                            jt_0 = (jm_charAt_1__hI(jr_aget(l_stringArray, l_index), (l_offset + l_currentLength)) <> 32)
                        EndIf
                        If Not jt_0 Then Exit
                        l_currentLength = (l_currentLength - 1)
                    Forever
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    If (l_currentLength <= 4) Then
                        l_currentLength = l_linePortion
                    EndIf
                EndIf
                jt_4 = this
                jt_5 = l_graphics
                jt_6 = l_string
                jt_7 = l_offset
                jt_8 = l_currentLength
                jt_9 = l_x
                jt_3 = l_y
                jt_2 = l_index
                jt_1 = l_extraLines
                l_extraLines = l_extraLines + 1
                jm_drawCenterString_6__hOSIIII__xGraphics_String_int_int_int_int(jt_4, jt_5, jt_6, jt_7, jt_8, jt_9, (jt_3 + ((((jt_2 + jt_1)) * l_charHeight))))
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_offset = (l_offset + l_currentLength)
                l_currentLength = l_linePortion
            Wend
            If (jexc <> 0) Then
                Exit
            EndIf
            l_extraLines = (l_extraLines - 1)
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_252ede954036a357 " currentLength: "
; jstr jls_7705acd2d1fa08e7 " offset: "
; jstr jls_920b9fb0d9d09e87 "Exception: stringLength: "
; jstr jls_f23058bb2f7659d0 "drawCenterString"

