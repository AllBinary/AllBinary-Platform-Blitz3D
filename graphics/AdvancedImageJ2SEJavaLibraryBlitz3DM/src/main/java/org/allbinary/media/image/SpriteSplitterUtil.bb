; jpackage org.allbinary.media.image
; jclass SpriteSplitterUtil extends Object
; jfield SpriteSplitterUtil logUtil commonSeps commonStrings ANIMATIONS_LABELS DIRECTIONAL_ANIMATIONS HORIZONTAL_ANIMATIONS HORIZONTAL_SPRITE ROW_NAME _ROW
Global SpriteSplitterUtil__sinit% = 0
Global SpriteSplitterUtil__sv_instance% = 0
Function SpriteSplitterUtil__sget_instance%()
    SpriteSplitterUtil__clinit()
    Return SpriteSplitterUtil__sv_instance
    Return 0
End Function
Function SpriteSplitterUtil__sset_instance%(v%)
    SpriteSplitterUtil__clinit()
    SpriteSplitterUtil__sv_instance = v
    Return v
    Return 0
End Function
Function SpriteSplitterUtil__clinit%()
    If (SpriteSplitterUtil__sinit <> 0) Then
        Return 0
    EndIf
    SpriteSplitterUtil__sinit = 1
    Object__clinit()
    SpriteSplitterUtil__sv_instance = SpriteSplitterUtil__new_0()
    Return 0
    Return 0
End Function
Function SpriteSplitterUtil__initFields%(this%)
    Local jt_0%, jt_1%, jt_2%, jt_3%
    SpriteSplitterUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    SpriteSplitterUtil__uset_commonSeps(this, CommonSeps__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    SpriteSplitterUtil__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_1 = this
    jt_0 = jr_newArray(6)
    jr_aput(jt_0, 0, jr_str(jls_532442c15d17d28f))
    jr_aput(jt_0, 1, jr_str(jls_180daedd76cf5c0b))
    jr_aput(jt_0, 2, jr_str(jls_180daedd76cf5c0b))
    jr_aput(jt_0, 3, jr_str(jls_532442c15d17d28f))
    jr_aput(jt_0, 4, jr_str(jls_180daedd76cf5c0b))
    jr_aput(jt_0, 5, jr_str(jls_532442c15d17d28f))
    SpriteSplitterUtil__uset_ANIMATIONS_LABELS(jt_1, jt_0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SpriteSplitterUtil__uset_DIRECTIONAL_ANIMATIONS(this, jr_str(jls_a533bda4a0ad45d1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SpriteSplitterUtil__uset_HORIZONTAL_ANIMATIONS(this, jr_str(jls_1ef17e59236243f7))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SpriteSplitterUtil__uset_HORIZONTAL_SPRITE(this, jr_str(jls_70ede014ae79dc09))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_3 = this
    jt_2 = jr_newArray(4)
    jr_aput(jt_2, 0, jr_str(jls_ec2f993aec2c27fc))
    jr_aput(jt_2, 1, jr_str(jls_46f9631576015f35))
    jr_aput(jt_2, 2, jr_str(jls_fc7e987f23de5bd6))
    jr_aput(jt_2, 3, jr_str(jls_a12b1ad5e9a95564))
    SpriteSplitterUtil__uset_ROW_NAME(jt_3, jt_2)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SpriteSplitterUtil__uset__ROW(this, jr_str(jls_eeba5a4a9cf831c2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SpriteSplitterUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return SpriteSplitterUtil__initFields(this)
    Return 0
End Function
Function SpriteSplitterUtil__new_0%()
    Local this%
    SpriteSplitterUtil__clinit()
    this = jnew(jcid_SpriteSplitterUtil, jsize_SpriteSplitterUtil)
    SpriteSplitterUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SpriteSplitterUtil__s_getInstance_0%()
    SpriteSplitterUtil__clinit()
    Return SpriteSplitterUtil__sget_instance()
    Return 0
    Return 0
End Function
Function SpriteSplitterUtil__m_process_9__pOIIIIIISO%(this%, p_imageProcessorInput%, p_totalFrames%, p_totalAnimations%, p_widthReduction%, p_heightReduction%, p_increaseWidth%, p_increaseHeight%, p_spriteType%, p_visitor%)
    Local l_imageProcessorInput%, l_totalFrames%, l_totalAnimations%, l_widthReduction%, l_heightReduction%
    Local l_increaseWidth%, l_increaseHeight%, l_spriteType%, l_visitor%, l_bufferedImage%, l_generatedBufferedImageArray%
    Local l_bufferedImageArray%, l_index%, jfirst_N70170%, l_cellHeight%, l_cellWidth%, l_columns%
    Local l_rows%, l_imageUtil%, l_nameEnding%, l_x%, l_y%, l_index2%, jfirst_N73134%, l_index3%
    Local jfirst_N73180%, l_imageUnifierProperties%, l_imageUnifierCell%, jfirst_N74276%, l_tempBufferedImageArray%
    Local jfirst_N74388%, l_generatedBufferedImage%, l_totalFrames2%, jfirst_N70774%, jfirst_N70820%
    Local jfirst_N71973%, jfirst_N72085%
    l_imageProcessorInput = p_imageProcessorInput
    l_totalFrames = p_totalFrames
    l_totalAnimations = p_totalAnimations
    l_widthReduction = p_widthReduction
    l_heightReduction = p_heightReduction
    l_increaseWidth = p_increaseWidth
    l_increaseHeight = p_increaseHeight
    l_spriteType = p_spriteType
    l_visitor = p_visitor
    l_bufferedImage = 0
    l_generatedBufferedImageArray = 0
    l_bufferedImageArray = jm_getBufferedImageArray_0(l_imageProcessorInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N70170 = 1
    Repeat
        If (Not jfirst_N70170) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N70170 = 0
        If (Not (l_index < jr_alen(l_bufferedImageArray))) Then
            Exit
        EndIf
        l_bufferedImage = jr_aget(l_bufferedImageArray, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(SpriteSplitterUtil__uget_logUtil(this), l_spriteType, this, jgetf_RUN(SpriteSplitterUtil__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_spriteType = SpriteSplitterUtil__uget_HORIZONTAL_SPRITE(this)) Then
            l_cellHeight = jidiv(jm_getHeight_0(l_bufferedImage), l_totalAnimations)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_cellWidth = jidiv(jm_getWidth_0(l_bufferedImage), l_totalFrames)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_columns = l_totalFrames
            l_rows = l_totalAnimations
            l_generatedBufferedImageArray = jr_newArray2(l_rows, l_columns)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_putF_3__hSOS(SpriteSplitterUtil__uget_logUtil(this), jr_concat(jr_concat(jr_concat(jr_str(jls_ce6375eb44c090a0), jr_strOfLong(l_columns)), jr_str(jls_f15faeeaf2da39f0)), jr_strOfLong(l_rows)), this, jgetf_RUN(SpriteSplitterUtil__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_putF_3__hSOS(SpriteSplitterUtil__uget_logUtil(this), jr_concat(jr_concat(jr_concat(jr_str(jls_3a7a7fbe1c676a94), jr_strOfLong(l_cellHeight)), jr_str(jls_c3aae1bb2362d535)), jr_strOfLong(l_cellWidth)), this, jgetf_RUN(SpriteSplitterUtil__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_imageUtil = ImageUtil__s_getInstance_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            l_nameEnding = 0
            l_x = 0
            l_y = 0
            l_index2 = 0
            jfirst_N73134 = 1
            Repeat
                If (Not jfirst_N73134) Then
                    l_index2 = (l_index2 + 1)
                EndIf
                jfirst_N73134 = 0
                If (Not (l_index2 < l_rows)) Then
                    Exit
                EndIf
                l_y = (l_cellHeight * l_index2)
                l_index3 = 0
                jfirst_N73180 = 1
                Repeat
                    If (Not jfirst_N73180) Then
                        l_index3 = (l_index3 + 1)
                    EndIf
                    jfirst_N73180 = 0
                    If (Not (l_index3 < l_columns)) Then
                        Exit
                    EndIf
                    l_x = (l_cellWidth * l_index3)
                    jr_aset(jr_aget(l_generatedBufferedImageArray, l_index2), l_index3, jm_getSubimage_4__hIIII(l_bufferedImage, (l_x + l_widthReduction), (l_y + l_heightReduction), (l_cellWidth - ((l_widthReduction * 2))), (l_cellHeight - ((l_heightReduction * 2)))))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    If ((l_increaseWidth <> 0) Or (l_increaseHeight <> 0)) Then
                        jr_aset(jr_aget(l_generatedBufferedImageArray, l_index2), l_index3, jm_createBufferedImageAllowTranslate_5__hUIIZZ(l_imageUtil, jr_aget(jr_aget(l_generatedBufferedImageArray, l_index2), l_index3), (l_cellWidth + l_increaseWidth), (l_cellHeight + l_increaseHeight), 0, 1))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                    l_nameEnding = jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(jm_appendint_1__hI(StringMaker__new_0(), l_index2), jgetf_UNDERSCORE(SpriteSplitterUtil__uget_commonSeps(this))), l_index3))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_visit_3__hUSI(l_visitor, jr_aget(jr_aget(l_generatedBufferedImageArray, l_index2), l_index3), l_nameEnding, l_index)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                Forever
                If (jexc <> 0) Then
                    Exit
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_putF_3__hSOS(SpriteSplitterUtil__uget_logUtil(this), jr_str(jls_e9c322de2046c716), this, jgetf_RUN(SpriteSplitterUtil__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_imageUnifierProperties = ImageUnifierProperties__new_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setRows_1__hU(l_imageUnifierProperties, Integer__s_valueOf_1__hI(1))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setColumns_1__hU(l_imageUnifierProperties, Integer__s_valueOf_1__hI(l_columns))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_imageUnifierCell = ImageUnifierCell__new_2(Integer__s_valueOf_1__hI((l_cellWidth - ((2 * l_widthReduction)))), Integer__s_valueOf_1__hI((l_cellHeight - ((2 * l_heightReduction)))))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setImageUnifierCell_1__hO(l_imageUnifierProperties, l_imageUnifierCell)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_index2 = 0
            jfirst_N74276 = 1
            Repeat
                If (Not jfirst_N74276) Then
                    l_index2 = (l_index2 + 1)
                EndIf
                jfirst_N74276 = 0
                If (Not (l_index2 < l_rows)) Then
                    Exit
                EndIf
                l_y = (l_cellHeight * l_index2)
                l_tempBufferedImageArray = jr_newArray(l_columns)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_index3 = 0
                jfirst_N74388 = 1
                Repeat
                    If (Not jfirst_N74388) Then
                        l_index3 = (l_index3 + 1)
                    EndIf
                    jfirst_N74388 = 0
                    If (Not (l_index3 < l_columns)) Then
                        Exit
                    EndIf
                    jr_aset(l_tempBufferedImageArray, l_index3, jr_aget(jr_aget(l_generatedBufferedImageArray, l_index2), l_index3))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    l_nameEnding = jm_toString_0(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(jm_appendint_1__hI(StringMaker__new_0(), l_index2), jgetf_UNDERSCORE(SpriteSplitterUtil__uget_commonSeps(this))), 1), SpriteSplitterUtil__uget__ROW(this)))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                Forever
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_generatedBufferedImage = jm_getImage_2__hAO(ImageUnifierUtil__s_getInstance_0(), l_tempBufferedImageArray, l_imageUnifierProperties)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_visit_3__hOSI(l_visitor, l_generatedBufferedImage, l_nameEnding, l_index)
                If (jexc <> 0) Then
                    Exit
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
        ElseIf (l_spriteType = SpriteSplitterUtil__uget_HORIZONTAL_ANIMATIONS(this)) Then
        ElseIf (l_spriteType = SpriteSplitterUtil__uget_DIRECTIONAL_ANIMATIONS(this)) Then
            l_totalFrames2 = 4
            l_cellHeight = jidiv(jm_getHeight_0(l_bufferedImage), l_totalFrames2)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_cellWidth = jidiv(jm_getWidth_0(l_bufferedImage), l_totalAnimations)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_columns = l_totalAnimations
            l_rows = l_totalFrames2
            l_generatedBufferedImageArray = jr_newArray2(l_rows, l_columns)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_putF_3__hSOS(SpriteSplitterUtil__uget_logUtil(this), jr_str(jls_2d767d6faf80176b), this, jgetf_RUN(SpriteSplitterUtil__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_nameEnding = 0
            l_x = 0
            l_y = 0
            l_index2 = 0
            jfirst_N70774 = 1
            Repeat
                If (Not jfirst_N70774) Then
                    l_index2 = (l_index2 + 1)
                EndIf
                jfirst_N70774 = 0
                If (Not (l_index2 < l_rows)) Then
                    Exit
                EndIf
                l_y = (l_cellHeight * l_index2)
                l_index3 = 0
                jfirst_N70820 = 1
                Repeat
                    If (Not jfirst_N70820) Then
                        l_index3 = (l_index3 + 1)
                    EndIf
                    jfirst_N70820 = 0
                    If (Not (l_index3 < l_columns)) Then
                        Exit
                    EndIf
                    l_x = (l_cellWidth * l_index3)
                    jr_aset(jr_aget(l_generatedBufferedImageArray, l_index2), l_index3, jm_getSubimage_4__hIIII(l_bufferedImage, (l_x + l_widthReduction), (l_y + l_heightReduction), (l_cellWidth - ((l_widthReduction * 2))), (l_cellHeight - ((l_heightReduction * 2)))))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    If ((l_increaseWidth <> 0) Or (l_increaseHeight <> 0)) Then
                        jr_aset(jr_aget(l_generatedBufferedImageArray, l_index2), l_index3, jm_createBufferedImageAllowTranslate_5__hUIIZZ(ImageUtil__s_getInstance_0(), jr_aget(jr_aget(l_generatedBufferedImageArray, l_index2), l_index3), (l_cellWidth + l_increaseWidth), (l_cellHeight + l_increaseHeight), 0, 1))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                    l_nameEnding = jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(jm_append_1__hU(StringMaker__new_0(), jr_aget(jgetf_DIRECTION_NAME(SpriteSplitterUtil__uget_commonStrings(this)), l_index2)), jgetf_UNDERSCORE(SpriteSplitterUtil__uget_commonSeps(this))), l_index3))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_visit_3__hUSI(l_visitor, jr_aget(jr_aget(l_generatedBufferedImageArray, l_index2), l_index3), l_nameEnding, l_index)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                Forever
                If (jexc <> 0) Then
                    Exit
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
            l_imageUnifierProperties = ImageUnifierProperties__new_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setRows_1__hU(l_imageUnifierProperties, Integer__s_valueOf_1__hI(1))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setColumns_1__hU(l_imageUnifierProperties, Integer__s_valueOf_1__hI(l_columns))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_imageUnifierCell = ImageUnifierCell__new_2((Integer__s_valueOf_1__hI((l_cellWidth - ((2 * l_widthReduction)))) + l_increaseWidth), Integer__s_valueOf_1__hI(((l_cellHeight - ((2 * l_heightReduction))) + l_increaseHeight)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setImageUnifierCell_1__hO(l_imageUnifierProperties, l_imageUnifierCell)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_putF_3__hSOS(SpriteSplitterUtil__uget_logUtil(this), jr_str(jls_777eb6d25a0a1c30), this, jgetf_RUN(SpriteSplitterUtil__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_index2 = 0
            jfirst_N71973 = 1
            Repeat
                If (Not jfirst_N71973) Then
                    l_index2 = (l_index2 + 1)
                EndIf
                jfirst_N71973 = 0
                If (Not (l_index2 < l_rows)) Then
                    Exit
                EndIf
                l_y = (l_cellHeight * l_index2)
                l_tempBufferedImageArray = jr_newArray(l_columns)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_index3 = 0
                jfirst_N72085 = 1
                Repeat
                    If (Not jfirst_N72085) Then
                        l_index3 = (l_index3 + 1)
                    EndIf
                    jfirst_N72085 = 0
                    If (Not (l_index3 < l_columns)) Then
                        Exit
                    EndIf
                    jr_aset(l_tempBufferedImageArray, l_index3, jr_aget(jr_aget(l_generatedBufferedImageArray, l_index2), l_index3))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    l_nameEnding = jm_toString_0(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(jm_append_1__hU(StringMaker__new_0(), jr_aget(jgetf_DIRECTION_NAME(SpriteSplitterUtil__uget_commonStrings(this)), l_index2)), jgetf_UNDERSCORE(SpriteSplitterUtil__uget_commonSeps(this))), 1), SpriteSplitterUtil__uget__ROW(this)))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                Forever
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_generatedBufferedImage = jm_getImage_2__hAO(ImageUnifierUtil__s_getInstance_0(), l_tempBufferedImageArray, l_imageUnifierProperties)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_visit_3__hOSI(l_visitor, l_generatedBufferedImage, l_nameEnding, l_index)
                If (jexc <> 0) Then
                    Exit
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_180daedd76cf5c0b "Column Total:"
; jstr jls_1ef17e59236243f7 "Horizontal Animations"
; jstr jls_2d767d6faf80176b "Processing Individual Cells for each Direction"
; jstr jls_3a7a7fbe1c676a94 "Processing Individual Cells cellHeight: "
; jstr jls_46f9631576015f35 "walk"
; jstr jls_532442c15d17d28f "Row Total:"
; jstr jls_70ede014ae79dc09 "Horizontal A=R=Y F=C=X"
; jstr jls_777eb6d25a0a1c30 "Processing Rows from Cells for each Direction"
; jstr jls_a12b1ad5e9a95564 "defeat"
; jstr jls_a533bda4a0ad45d1 "Directional DLRU"
; jstr jls_c3aae1bb2362d535 " cellWidth: "
; jstr jls_ce6375eb44c090a0 "Processing Individual Cells columns: "
; jstr jls_e9c322de2046c716 "Processing Rows from Cells"
; jstr jls_ec2f993aec2c27fc "idle"
; jstr jls_eeba5a4a9cf831c2 "_row"
; jstr jls_f15faeeaf2da39f0 " rows: "
; jstr jls_fc7e987f23de5bd6 "attack"

