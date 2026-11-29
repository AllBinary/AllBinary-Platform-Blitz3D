; jpackage org.allbinary.emulator.device
; jclass TrueTypeFontUtil extends TrueTypeFontUtilBase
; jfield TrueTypeFontUtil logUtil preResourceImageUtil realFontSize fontImage
Global TrueTypeFontUtil__sinit% = 0
Global TrueTypeFontUtil__sv_instance% = 0
Function TrueTypeFontUtil__sget_instance%()
    TrueTypeFontUtil__clinit()
    Return TrueTypeFontUtil__sv_instance
    Return 0
End Function
Function TrueTypeFontUtil__sset_instance%(v%)
    TrueTypeFontUtil__clinit()
    TrueTypeFontUtil__sv_instance = v
    Return v
    Return 0
End Function
Function TrueTypeFontUtil__clinit%()
    If (TrueTypeFontUtil__sinit <> 0) Then
        Return 0
    EndIf
    TrueTypeFontUtil__sinit = 1
    TrueTypeFontUtilBase__clinit()
    TrueTypeFontUtil__sv_instance = TrueTypeFontUtil__new_0()
    Return 0
    Return 0
End Function
Function TrueTypeFontUtil__initFields%(this%)
    TrueTypeFontUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TrueTypeFontUtil__uset_preResourceImageUtil(this, PreResourceImageUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TrueTypeFontUtil__uset_realFontSize(this, 18)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TrueTypeFontUtil__uset_fontImage(this, OpenGLESImage__sget_NULL_OPENGL_IMAGE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TrueTypeFontUtil__s_getInstance_0%()
    TrueTypeFontUtil__clinit()
    Return TrueTypeFontUtil__sget_instance()
    Return 0
    Return 0
End Function
Function TrueTypeFontUtil__init_0%(this%)
    TrueTypeFontUtilBase__init_1(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TrueTypeFontUtil__initFields(this)
    Return 0
    Return 0
End Function
Function TrueTypeFontUtil__new_0%()
    Local this%
    TrueTypeFontUtil__clinit()
    this = jnew(jcid_TrueTypeFontUtil, jsize_TrueTypeFontUtil)
    TrueTypeFontUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TrueTypeFontUtil__m_saveFontAtlasAsFile_0%(this%)
    Local l_commonStrings%, l_file%, l_path%, l_fos%, l_bitmap%, jt_0%, l_e%
    Repeat
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_file = jm_getFilesDir_0(jm_getContext_0(ResourceUtil__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_path = jr_concat(jr_strOf(jm_getAbsolutePath_0(l_file)), jgetf_FONT_ATLAS(CanvasStrings__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(TrueTypeFontUtil__uget_logUtil(this), l_path, this, jgetf_CONSTRUCTOR(l_commonStrings))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_fos = FileOutputStream__new_1(l_path)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_bitmap = jm_getBitmap_0((jm_getImage_0(jgetf_openGLBitmap(TrueTypeFontUtil__uget_fontImage(this)))))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_compress_3__hUIO(l_bitmap, jgetf_PNG(Bitmap__sget_CompressFormat()), 100, l_fos)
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
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        PreLogUtil__s_putOE_4__hSOSU(jgetf_EXCEPTION(l_commonStrings), this, jgetf_EXCEPTION(l_commonStrings), l_e)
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
Function TrueTypeFontUtil__m_getFontBitmapGL_4__pOSIO%(this%, p_gl%, p_filename%, p_cellSize%, p_basicColor%)
    Local l_gl%, l_filename%, l_cellSize%, l_basicColor%, l_cellsPerRow2%, l_cellsPerRow3%, l_cellsPerRow4%
    Local l_cellsPerRow5%, l_cellsPerRow6%, l_cellsPerRow7%, l_typeface%, l_textureSize%, l_bitmap%
    Local l_canvas%, l_paint%, l_biggestHeight%, l_bounds%, l_x%, l_y%, l_index%, jfirst_N84472%
    Local l_image%
    l_gl = p_gl
    l_filename = p_filename
    l_cellSize = p_cellSize
    l_basicColor = p_basicColor
    If (TrueTypeFontUtil__uget_fontImage(this) = OpenGLESImage__sget_NULL_OPENGL_IMAGE()) Then
        l_cellsPerRow2 = (TrueTypeFontUtil__uget_CELLS_PER_ROW(this) * 2)
        l_cellsPerRow3 = (TrueTypeFontUtil__uget_CELLS_PER_ROW(this) * 3)
        l_cellsPerRow4 = (TrueTypeFontUtil__uget_CELLS_PER_ROW(this) * 4)
        l_cellsPerRow5 = (TrueTypeFontUtil__uget_CELLS_PER_ROW(this) * 5)
        l_cellsPerRow6 = (TrueTypeFontUtil__uget_CELLS_PER_ROW(this) * 6)
        l_cellsPerRow7 = (TrueTypeFontUtil__uget_CELLS_PER_ROW(this) * 7)
        l_typeface = Typeface__sget_DEFAULT()
        l_textureSize = jm_getAsTextureSize_1__hU(this, (TrueTypeFontUtil__uget_CELLS_PER_ROW(this) * l_cellSize))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_bitmap = Bitmap__s_createBitmap_3__hIIU(l_textureSize, l_textureSize, jgetf_ARGB_8888(Bitmap__sget_Config()))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_canvas = Canvas__new_1(l_bitmap)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_paint = Paint__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setTypeface_1__hO(l_paint, l_typeface)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setTextSize_1__hD(l_paint, jl2d(TrueTypeFontUtil__uget_realFontSize(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setAlpha_1__hI(l_paint, jgetf_alpha(l_basicColor))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setColor_1__hI(l_paint, jm_intValue_0(l_basicColor))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_biggestHeight = 0
        l_bounds = Rect__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_x = 0
        l_y = 0
        l_index = 0
        jfirst_N84472 = 1
        Repeat
            If (Not jfirst_N84472) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N84472 = 0
            If (Not (l_index < TrueTypeFontUtil__uget_size(this))) Then
                Exit
            EndIf
            jr_aset(TrueTypeFontUtil__uget_characterArray(this), 0, jm_charAt_1__hI(TrueTypeFontUtil__uget_pattern(this), l_index))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_getTextBounds_4__hUIIO(l_paint, TrueTypeFontUtil__uget_characterArray(this), 0, 1, l_bounds)
            If (jexc <> 0) Then
                Exit
            EndIf
            jr_aset(TrueTypeFontUtil__uget__characterWidth(this), l_index, jgetf_right(l_bounds))
            If (jexc <> 0) Then
                Exit
            EndIf
            If ((jgetf_bottom(l_bounds) - jgetf_top(l_bounds)) > l_biggestHeight) Then
                l_biggestHeight = (jgetf_bottom(l_bounds) - jgetf_top(l_bounds))
            EndIf
            l_x = ((jirem(l_index, TrueTypeFontUtil__uget_CELLS_PER_ROW(this))) * l_cellSize)
            l_x = (l_x + (jishr(l_cellSize, 1)))
            l_x = (l_x - (jishr(jr_aget(TrueTypeFontUtil__uget__characterWidth(this), l_index), 1)))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_y = 0
            If (l_index >= TrueTypeFontUtil__uget_CELLS_PER_ROW(this)) Then
                l_y = (l_y + l_cellSize)
            EndIf
            If (l_index >= l_cellsPerRow2) Then
                l_y = (l_y + l_cellSize)
            EndIf
            If (l_index >= l_cellsPerRow3) Then
                l_y = (l_y + l_cellSize)
            EndIf
            If (l_index >= l_cellsPerRow4) Then
                l_y = (l_y + l_cellSize)
            EndIf
            If (l_index >= l_cellsPerRow5) Then
                l_y = (l_y + l_cellSize)
            EndIf
            If (l_index >= l_cellsPerRow6) Then
                l_y = (l_y + l_cellSize)
            EndIf
            If (l_index >= l_cellsPerRow7) Then
                l_y = (l_y + l_cellSize)
            EndIf
            l_y = (l_y + l_cellSize)
            l_y = (l_y - (jishr(l_cellSize, 2)))
            jm_drawText_6__hUIIDDO(l_canvas, TrueTypeFontUtil__uget_characterArray(this), 0, 1, jd((jf(jl2d(l_x)) - jf(1077936128))), jd((jf(jl2d(l_y)) - jf(1086324736))), l_paint)
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_save_0(l_canvas)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_image = AndroidImmutableImage__s_create_1__hO(l_bitmap)
        If (jexc <> 0) Then
            Return 0
        EndIf
        TrueTypeFontUtil__uset_fontImage(this, jm_encapsulate_1__hO(TrueTypeFontUtil__uget_preResourceImageUtil(this), l_image))
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return TrueTypeFontUtil__uget_fontImage(this)
    Else
        Return TrueTypeFontUtil__uget_fontImage(this)
    EndIf
    Return 0
    Return 0
End Function
Function TrueTypeFontUtil__m_getFontWidths_2__pSI%(this%, p_filename%, p_fontSize%)
    Local l_filename%, l_fontSize%, l_typeface%, l_paint%, l_bounds%, l_index%, jfirst_N86100%
    Local jt_0%, jt_1%, jt_2%, jt_3%, jt_4%, jt_5%, jt_6%, jt_7%, jt_8%, jt_9%, jt_10%, jt_11%
    Local jt_12%, jt_13%, jt_14%, jt_15%, jt_16%, jt_17%, jt_18%, jt_19%, jt_20%, jt_21%, jt_22%
    Local jt_23%, jt_24%, jt_25%, jt_26%, jt_27%
    l_filename = p_filename
    l_fontSize = p_fontSize
    l_typeface = Typeface__sget_DEFAULT()
    l_paint = Paint__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTypeface_1__hO(l_paint, l_typeface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTextSize_1__hD(l_paint, jl2d(l_fontSize))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setARGB_4__hIIII(l_paint, 255, 255, 255, 255)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_bounds = Rect__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N86100 = 1
    Repeat
        If (Not jfirst_N86100) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N86100 = 0
        If (Not (l_index < TrueTypeFontUtil__uget_size(this))) Then
            Exit
        EndIf
        jr_aset(TrueTypeFontUtil__uget_characterArray(this), 0, jm_charAt_1__hI(TrueTypeFontUtil__uget_pattern(this), l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_getTextBounds_4__hUIIO(l_paint, TrueTypeFontUtil__uget_characterArray(this), 0, 1, l_bounds)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_index < TrueTypeFontUtil__uget_lastCapIndex(this)) Then
            If (jr_aget(TrueTypeFontUtil__uget_characterArray(this), 0) = 49) Then
                jr_aset(TrueTypeFontUtil__uget__characterWidth(this), l_index, (jgetf_right(l_bounds) + 3))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Else
                jt_0 = (jr_aget(TrueTypeFontUtil__uget_characterArray(this), 0) = 74)
                If Not jt_0 Then
                    jt_0 = (jr_aget(TrueTypeFontUtil__uget_characterArray(this), 0) = 86)
                EndIf
                jt_1 = jt_0
                If Not jt_1 Then
                    jt_1 = (jr_aget(TrueTypeFontUtil__uget_characterArray(this), 0) = 50)
                EndIf
                jt_2 = jt_1
                If Not jt_2 Then
                    jt_2 = (jr_aget(TrueTypeFontUtil__uget_characterArray(this), 0) = 57)
                EndIf
                jt_3 = jt_2
                If Not jt_3 Then
                    jt_3 = (jr_aget(TrueTypeFontUtil__uget_characterArray(this), 0) = 73)
                EndIf
                jt_4 = jt_3
                If Not jt_4 Then
                    jt_4 = (jr_aget(TrueTypeFontUtil__uget_characterArray(this), 0) = 78)
                EndIf
                jt_5 = jt_4
                If Not jt_5 Then
                    jt_5 = (jr_aget(TrueTypeFontUtil__uget_characterArray(this), 0) = 85)
                EndIf
                If jt_5 Then
                    jr_aset(TrueTypeFontUtil__uget__characterWidth(this), l_index, (jgetf_right(l_bounds) + 1))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                Else
                    jt_6 = (jr_aget(TrueTypeFontUtil__uget_characterArray(this), 0) = 52)
                    If Not jt_6 Then
                        jt_6 = (jr_aget(TrueTypeFontUtil__uget_characterArray(this), 0) = 67)
                    EndIf
                    jt_7 = jt_6
                    If Not jt_7 Then
                        jt_7 = (jr_aget(TrueTypeFontUtil__uget_characterArray(this), 0) = 69)
                    EndIf
                    jt_8 = jt_7
                    If Not jt_8 Then
                        jt_8 = (jr_aget(TrueTypeFontUtil__uget_characterArray(this), 0) = 79)
                    EndIf
                    If jt_8 Then
                        jr_aset(TrueTypeFontUtil__uget__characterWidth(this), l_index, (jgetf_right(l_bounds) - 2))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    Else
                        jt_9 = (jr_aget(TrueTypeFontUtil__uget_characterArray(this), 0) = 66)
                        If Not jt_9 Then
                            jt_9 = (jr_aget(TrueTypeFontUtil__uget_characterArray(this), 0) = 68)
                        EndIf
                        jt_10 = jt_9
                        If Not jt_10 Then
                            jt_10 = (jr_aget(TrueTypeFontUtil__uget_characterArray(this), 0) = 71)
                        EndIf
                        jt_11 = jt_10
                        If Not jt_11 Then
                            jt_11 = (jr_aget(TrueTypeFontUtil__uget_characterArray(this), 0) = 72)
                        EndIf
                        jt_12 = jt_11
                        If Not jt_12 Then
                            jt_12 = (jr_aget(TrueTypeFontUtil__uget_characterArray(this), 0) = 84)
                        EndIf
                        jt_13 = jt_12
                        If Not jt_13 Then
                            jt_13 = (jr_aget(TrueTypeFontUtil__uget_characterArray(this), 0) = 87)
                        EndIf
                        If jt_13 Then
                            jr_aset(TrueTypeFontUtil__uget__characterWidth(this), l_index, (jgetf_right(l_bounds) - 3))
                            If (jexc <> 0) Then
                                Exit
                            EndIf
                        Else
                            jt_14 = (jr_aget(TrueTypeFontUtil__uget_characterArray(this), 0) = 65)
                            If Not jt_14 Then
                                jt_14 = (jr_aget(TrueTypeFontUtil__uget_characterArray(this), 0) = 81)
                            EndIf
                            jt_15 = jt_14
                            If Not jt_15 Then
                                jt_15 = (jr_aget(TrueTypeFontUtil__uget_characterArray(this), 0) = 82)
                            EndIf
                            If jt_15 Then
                                jr_aset(TrueTypeFontUtil__uget__characterWidth(this), l_index, (jgetf_right(l_bounds) - 5))
                                If (jexc <> 0) Then
                                    Exit
                                EndIf
                            ElseIf (jr_aget(TrueTypeFontUtil__uget_characterArray(this), 0) = 77) Then
                                jr_aset(TrueTypeFontUtil__uget__characterWidth(this), l_index, (jgetf_right(l_bounds) - 6))
                                If (jexc <> 0) Then
                                    Exit
                                EndIf
                            ElseIf (jr_aget(TrueTypeFontUtil__uget_characterArray(this), 0) = 109) Then
                                jr_aset(TrueTypeFontUtil__uget__characterWidth(this), l_index, (jgetf_right(l_bounds) - 8))
                                If (jexc <> 0) Then
                                    Exit
                                EndIf
                            Else
                                jr_aset(TrueTypeFontUtil__uget__characterWidth(this), l_index, jgetf_right(l_bounds))
                                If (jexc <> 0) Then
                                    Exit
                                EndIf
                            EndIf
                        EndIf
                    EndIf
                EndIf
            EndIf
        Else
            If (jr_aget(TrueTypeFontUtil__uget_characterArray(this), 0) = 32) Then
                jr_aset(TrueTypeFontUtil__uget__characterWidth(this), l_index, (jgetf_right(l_bounds) + 10))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Else
                jt_16 = (jr_aget(TrueTypeFontUtil__uget_characterArray(this), 0) = 108)
                If Not jt_16 Then
                    jt_16 = (jr_aget(TrueTypeFontUtil__uget_characterArray(this), 0) = 105)
                EndIf
                jt_17 = jt_16
                If Not jt_17 Then
                    jt_17 = (jr_aget(TrueTypeFontUtil__uget_characterArray(this), 0) = 106)
                EndIf
                jt_18 = jt_17
                If Not jt_18 Then
                    jt_18 = (jr_aget(TrueTypeFontUtil__uget_characterArray(this), 0) = 46)
                EndIf
                jt_19 = jt_18
                If Not jt_19 Then
                    jt_19 = (jr_aget(TrueTypeFontUtil__uget_characterArray(this), 0) = 33)
                EndIf
                jt_20 = jt_19
                If Not jt_20 Then
                    jt_20 = (jr_aget(TrueTypeFontUtil__uget_characterArray(this), 0) = 124)
                EndIf
                If jt_20 Then
                    jr_aset(TrueTypeFontUtil__uget__characterWidth(this), l_index, (jgetf_right(l_bounds) + 6))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                Else
                    jt_21 = (jr_aget(TrueTypeFontUtil__uget_characterArray(this), 0) = 102)
                    If Not jt_21 Then
                        jt_21 = (jr_aget(TrueTypeFontUtil__uget_characterArray(this), 0) = 116)
                    EndIf
                    jt_22 = jt_21
                    If Not jt_22 Then
                        jt_22 = (jr_aget(TrueTypeFontUtil__uget_characterArray(this), 0) = 117)
                    EndIf
                    jt_23 = jt_22
                    If Not jt_23 Then
                        jt_23 = (jr_aget(TrueTypeFontUtil__uget_characterArray(this), 0) = 118)
                    EndIf
                    If jt_23 Then
                        jr_aset(TrueTypeFontUtil__uget__characterWidth(this), l_index, (jgetf_right(l_bounds) + 1))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    ElseIf (jr_aget(TrueTypeFontUtil__uget_characterArray(this), 0) = 114) Then
                        jr_aset(TrueTypeFontUtil__uget__characterWidth(this), l_index, (jgetf_right(l_bounds) + 2))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    Else
                        jt_24 = (jr_aget(TrueTypeFontUtil__uget_characterArray(this), 0) = 97)
                        If Not jt_24 Then
                            jt_24 = (jr_aget(TrueTypeFontUtil__uget_characterArray(this), 0) = 98)
                        EndIf
                        jt_25 = jt_24
                        If Not jt_25 Then
                            jt_25 = (jr_aget(TrueTypeFontUtil__uget_characterArray(this), 0) = 103)
                        EndIf
                        jt_26 = jt_25
                        If Not jt_26 Then
                            jt_26 = (jr_aget(TrueTypeFontUtil__uget_characterArray(this), 0) = 117)
                        EndIf
                        If jt_26 Then
                            jr_aset(TrueTypeFontUtil__uget__characterWidth(this), l_index, (jgetf_right(l_bounds) - 1))
                            If (jexc <> 0) Then
                                Exit
                            EndIf
                        Else
                            jt_27 = (jr_aget(TrueTypeFontUtil__uget_characterArray(this), 0) = 111)
                            If Not jt_27 Then
                                jt_27 = (jr_aget(TrueTypeFontUtil__uget_characterArray(this), 0) = 101)
                            EndIf
                            If jt_27 Then
                                jr_aset(TrueTypeFontUtil__uget__characterWidth(this), l_index, (jgetf_right(l_bounds) - 2))
                                If (jexc <> 0) Then
                                    Exit
                                EndIf
                            ElseIf (jr_aget(TrueTypeFontUtil__uget_characterArray(this), 0) = 109) Then
                                jr_aset(TrueTypeFontUtil__uget__characterWidth(this), l_index, (jgetf_right(l_bounds) - 7))
                                If (jexc <> 0) Then
                                    Exit
                                EndIf
                            Else
                                jr_aset(TrueTypeFontUtil__uget__characterWidth(this), l_index, jgetf_right(l_bounds))
                                If (jexc <> 0) Then
                                    Exit
                                EndIf
                            EndIf
                        EndIf
                    EndIf
                EndIf
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(TrueTypeFontUtil__uget__characterWidth(this), 0, ((jishr(l_fontSize, 1)) - 2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return TrueTypeFontUtil__uget__characterWidth(this)
    Return 0
    Return 0
End Function

