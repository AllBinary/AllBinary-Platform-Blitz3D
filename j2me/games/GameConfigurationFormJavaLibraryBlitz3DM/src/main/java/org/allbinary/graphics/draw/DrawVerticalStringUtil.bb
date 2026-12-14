; jpackage org.allbinary.graphics.draw
; jclass DrawVerticalStringUtil extends Object
; jfield DrawVerticalStringUtil EMPTY_STRING anchor charHeight offsetY offsetXArray
Global DrawVerticalStringUtil__sinit% = 0
Global DrawVerticalStringUtil__sv_instance% = 0
Function DrawVerticalStringUtil__sget_instance%()
    DrawVerticalStringUtil__clinit()
    Return DrawVerticalStringUtil__sv_instance
    Return 0
End Function
Function DrawVerticalStringUtil__sset_instance%(v%)
    DrawVerticalStringUtil__clinit()
    DrawVerticalStringUtil__sv_instance = v
    Return v
    Return 0
End Function
Function DrawVerticalStringUtil__clinit%()
    If (DrawVerticalStringUtil__sinit <> 0) Then
        Return 0
    EndIf
    DrawVerticalStringUtil__sinit = 1
    Object__clinit()
    DrawVerticalStringUtil__sv_instance = DrawVerticalStringUtil__new_0()
    Return 0
    Return 0
End Function
Function DrawVerticalStringUtil__initFields%(this%)
    DrawVerticalStringUtil__uset_EMPTY_STRING(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DrawVerticalStringUtil__uset_anchor(this, Anchor__sget_TOP_LEFT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DrawVerticalStringUtil__uset_offsetXArray(this, jgetf_NULL_INT_ARRAY(NullUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DrawVerticalStringUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return DrawVerticalStringUtil__initFields(this)
    Return 0
End Function
Function DrawVerticalStringUtil__new_0%()
    Local this%
    DrawVerticalStringUtil__clinit()
    this = jnew(jcid_DrawVerticalStringUtil, jsize_DrawVerticalStringUtil)
    DrawVerticalStringUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DrawVerticalStringUtil__s_getInstance_0%()
    DrawVerticalStringUtil__clinit()
    Return DrawVerticalStringUtil__sget_instance()
    Return 0
    Return 0
End Function
Function DrawVerticalStringUtil__m_updateMeasurement_2__pOS%(this%, p_graphics%, p_string%)
    Local l_graphics%, l_string%, l_openGLFeatureUtil%, l_font%, l_size%, l_aChar%, l_offsetXArray%
    Local l_index%, jfirst_N69181%
    l_graphics = p_graphics
    l_string = p_string
    l_openGLFeatureUtil = OpenGLFeatureUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_font = jm_getFont_0(l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DrawVerticalStringUtil__uset_charHeight(this, jm_getHeight_0(l_font))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DrawVerticalStringUtil__uset_offsetY(this, 0)
    If (J2MEUtil__s_isHTML_0() <> 0) Then
        DrawVerticalStringUtil__uset_charHeight(this, (DrawVerticalStringUtil__uget_charHeight(this) + 1))
    ElseIf (jm_isAnyThreed_0(l_openGLFeatureUtil) <> 0) Then
        DrawVerticalStringUtil__uset_charHeight(this, (DrawVerticalStringUtil__uget_charHeight(this) + 2))
        If (AndroidUtil__s_isAndroid_0() <> 0) Then
        Else
            DrawVerticalStringUtil__uset_offsetY(this, (2 + (jidiv((DrawVerticalStringUtil__uget_charHeight(this) * 2), 3))))
        EndIf
    EndIf
    l_size = jm_length_0(l_string)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_aChar = 0
    l_offsetXArray = jr_newArray(l_size)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = (l_size - 1)
    jfirst_N69181 = 1
    Repeat
        If (Not jfirst_N69181) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N69181 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_aChar = jm_charAt_1__hI(l_string, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isAnyThreed_0(l_openGLFeatureUtil) <> 0) Then
            jr_aset(l_offsetXArray, l_index, jidiv(jm_charWidth_1__hC(l_font, l_aChar), 2))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    DrawVerticalStringUtil__uset_offsetXArray(this, l_offsetXArray)
    Return 0
    Return 0
End Function
Function DrawVerticalStringUtil__m_paintVerticle_5__pOSIII%(this%, p_graphics%, p_string%, p_x%, p_y%, p_anchor%)
    Local l_graphics%, l_string%, l_x%, l_y%, l_anchor%, l_size%, l_aChar%, l_index%, jfirst_N69573%
    l_graphics = p_graphics
    l_string = p_string
    l_x = p_x
    l_y = p_y
    l_anchor = p_anchor
    l_size = jm_length_0(l_string)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_aChar = 0
    l_index = (l_size - 1)
    jfirst_N69573 = 1
    Repeat
        If (Not jfirst_N69573) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N69573 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_aChar = jm_charAt_1__hI(l_string, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_drawChar_4__hCIII(l_graphics, l_aChar, (l_x + jr_aget(DrawVerticalStringUtil__uget_offsetXArray(this), l_index)), ((l_y + ((DrawVerticalStringUtil__uget_charHeight(this) * l_index))) + DrawVerticalStringUtil__uget_offsetY(this)), l_anchor)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DrawVerticalStringUtil__m_drawCenterString_6__pOSIIII%(this%, p_graphics%, p_string%, p_offset%, p_length%, p_x%, p_y%)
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
        jm_drawSubstring_6__hSIIIII(l_graphics, l_string, l_offset, l_length, (l_x - l_width), l_y, DrawVerticalStringUtil__uget_anchor(this))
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
Function DrawVerticalStringUtil__m_drawCenterStrings_5__pOAIII%(this%, p_graphics%, p_stringArray%, p_maxWidth%, p_x%, p_y%)
    Local l_graphics%, l_stringArray%, l_maxWidth%, l_x%, l_y%, l_extraLines%, l_index%, jfirst_N70517%
    Local l_string%, l_width%, l_minTotalLines%, l_linePortion%, l_offset%, l_currentLength%
    Local l_size%, jt_0%, jt_1%, jt_2%, jt_3%, jt_4%, jt_5%, jt_6%, jt_7%, jt_8%, jt_9%
    l_graphics = p_graphics
    l_stringArray = p_stringArray
    l_maxWidth = p_maxWidth
    l_x = p_x
    l_y = p_y
    l_extraLines = 0
    l_index = 0
    jfirst_N70517 = 1
    Repeat
        If (Not jfirst_N70517) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N70517 = 0
        If (Not (l_index < jr_alen(l_stringArray))) Then
            Exit
        EndIf
        l_string = jr_aget(l_stringArray, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_string <> DrawVerticalStringUtil__uget_EMPTY_STRING(this)) Then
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
                jm_drawCenterString_6__hOSIIII__xGraphics_String_int_int_int_int(jt_4, jt_5, jt_6, jt_7, jt_8, jt_9, (jt_3 + ((((jt_2 + jt_1)) * DrawVerticalStringUtil__uget_charHeight(this)))))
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

