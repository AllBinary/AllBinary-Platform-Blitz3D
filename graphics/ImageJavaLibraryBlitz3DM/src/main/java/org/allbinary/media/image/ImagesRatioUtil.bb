; jpackage org.allbinary.media.image
; jclass ImagesRatioUtil extends Object
; jfield ImagesRatioUtil logUtil imageUtil
Global ImagesRatioUtil__sinit% = 0
Global ImagesRatioUtil__sv_instance% = 0
Function ImagesRatioUtil__sget_instance%()
    ImagesRatioUtil__clinit()
    Return ImagesRatioUtil__sv_instance
    Return 0
End Function
Function ImagesRatioUtil__sset_instance%(v%)
    ImagesRatioUtil__clinit()
    ImagesRatioUtil__sv_instance = v
    Return v
    Return 0
End Function
Function ImagesRatioUtil__clinit%()
    If (ImagesRatioUtil__sinit <> 0) Then
        Return 0
    EndIf
    ImagesRatioUtil__sinit = 1
    Object__clinit()
    ImagesRatioUtil__sv_instance = ImagesRatioUtil__new_0()
    Return 0
    Return 0
End Function
Function ImagesRatioUtil__initFields%(this%)
    ImagesRatioUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImagesRatioUtil__uset_imageUtil(this, ImageUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImagesRatioUtil__s_getInstance_0%()
    ImagesRatioUtil__clinit()
    Return ImagesRatioUtil__sget_instance()
    Return 0
    Return 0
End Function
Function ImagesRatioUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImagesRatioUtil__initFields(this)
    Return 0
    Return 0
End Function
Function ImagesRatioUtil__new_0%()
    Local this%
    ImagesRatioUtil__clinit()
    this = jnew(jcid_ImagesRatioUtil, jsize_ImagesRatioUtil)
    ImagesRatioUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImagesRatioUtil__m_isEqual_2__pAI%(this%, p_bufferedImageArray%, p_totalImages%)
    Local l_bufferedImageArray%, l_totalImages%, l_end%, l_ratio%, l_index%, jfirst_N69540%
    l_bufferedImageArray = p_bufferedImageArray
    l_totalImages = p_totalImages
    l_end = l_totalImages
    If (jr_alen(l_bufferedImageArray) < l_totalImages) Then
        l_end = jr_alen(l_bufferedImageArray)
    EndIf
    l_ratio = (jd((jf(jl2d(jm_getWidth_0(jr_aget(l_bufferedImageArray, 0)))) / jf(jl2d(jm_getHeight_0(jr_aget(l_bufferedImageArray, 0)))))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 1
    jfirst_N69540 = 1
    Repeat
        If (Not jfirst_N69540) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N69540 = 0
        If (Not (l_index < l_end)) Then
            Exit
        EndIf
        If (jf(l_ratio) <> jf((jd((jf(jl2d(jm_getWidth_0(jr_aget(l_bufferedImageArray, l_index)))) / jf(jl2d(jm_getHeight_0(jr_aget(l_bufferedImageArray, l_index))))))))) Then
            Return 0
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 1
    Return 0
    Return 0
End Function
Function ImagesRatioUtil__m_getAverage_2__pAI%(this%, p_bufferedImageArray%, p_totalImages%)
    Local l_bufferedImageArray%, l_totalImages%, l_ratio%, l_end%, l_index%, jfirst_N69929%
    l_bufferedImageArray = p_bufferedImageArray
    l_totalImages = p_totalImages
    l_ratio = 0
    l_end = l_totalImages
    If (jr_alen(l_bufferedImageArray) < l_totalImages) Then
        l_end = jr_alen(l_bufferedImageArray)
    EndIf
    l_index = 0
    jfirst_N69929 = 1
    Repeat
        If (Not jfirst_N69929) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N69929 = 0
        If (Not (l_index < l_end)) Then
            Exit
        EndIf
        l_ratio = jd((jf(l_ratio) + jf((jd((jf(jl2d(jm_getWidth_0(jr_aget(l_bufferedImageArray, l_index)))) / jf(jl2d(jm_getHeight_0(jr_aget(l_bufferedImageArray, l_index))))))))))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return (jd((jf(l_ratio) / jf(jl2d(l_end)))))
    Return 0
    Return 0
End Function
Function ImagesRatioUtil__m_fudge_2__pOD%(this%, p_bufferedImage%, p_ratio%)
    Local l_bufferedImage%, l_ratio%, l_imageRatio%, l_point%, l_newHeight%, l_newWidth%, l_commonLabels%
    Local l_newBufferedImage%, l_g%, l_firstColumnBufferedImage%, l_lastColumnBufferedImage%
    Local l_index%, jfirst_N71318%, l_firstRowBufferedImage%, l_lastRowBufferedImage%, jfirst_N71759%
    l_bufferedImage = p_bufferedImage
    l_ratio = p_ratio
    l_imageRatio = (jd((jf(jl2d(jm_getWidth_0(l_bufferedImage))) / jf(jl2d(jm_getHeight_0(l_bufferedImage))))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_point = Point__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_newHeight = jm_getHeight_0(l_bufferedImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_newWidth = jm_getWidth_0(l_bufferedImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jf(l_ratio) > jf(l_imageRatio)) Then
        l_newWidth = jr_d2i((jd((jf(jl2d(jm_getHeight_0(l_bufferedImage))) * jf(l_ratio)))))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jsetf_x(l_point, jidiv(((l_newWidth - jm_getWidth_0(l_bufferedImage))), 2))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        l_newHeight = jr_d2i((jd((jf(jl2d(jm_getWidth_0(l_bufferedImage))) / jf(l_ratio)))))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jsetf_y(l_point, jidiv(((l_newHeight - jm_getHeight_0(l_bufferedImage))), 2))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_commonLabels = CommonLabels__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(ImagesRatioUtil__uget_logUtil(this), jr_concat(jr_concat(jr_concat(jr_concat(jr_concat(jr_concat(jr_concat(jr_concat(jr_concat(jgetf_WIDTH_LABEL(l_commonLabels), jr_strOfLong(jm_getWidth_0(l_bufferedImage))), jr_str(jls_8412c690cd51d723)), jr_strOfLong(l_newWidth)), jgetf_HEIGHT_LABEL(l_commonLabels)), jr_strOfLong(jm_getHeight_0(l_bufferedImage))), jr_str(jls_db45dd4de3632c6a)), jr_strOfLong(l_newHeight)), jr_str(jls_682551fcefc3d62b)), jr_strOfDouble((jd((jf(jl2d(l_newWidth)) / jf(jl2d(l_newHeight))))))), this, jr_str(jls_7921903964212cc3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_newBufferedImage = jm_create_2__hII(ImagesRatioUtil__uget_imageUtil(this), l_newWidth, l_newHeight)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_g = jm_createGraphics_0(l_newBufferedImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jgetf_x(l_point) > 0) Then
        l_firstColumnBufferedImage = jm_getSubimage_4__hIIII(l_bufferedImage, 0, 0, 1, jm_getHeight_0(l_bufferedImage))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_lastColumnBufferedImage = jm_getSubimage_4__hIIII(l_bufferedImage, (jm_getWidth_0(l_bufferedImage) - 1), 0, 1, jm_getHeight_0(l_bufferedImage))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(ImagesRatioUtil__uget_logUtil(this), jr_str(jls_21faca69a68cf55e), this, jr_str(jls_7921903964212cc3))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_index = 0
        jfirst_N71318 = 1
        Repeat
            If (Not jfirst_N71318) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N71318 = 0
            If (Not (l_index < jgetf_x(l_point))) Then
                Exit
            EndIf
            jm_drawImage_4__hOIIN(l_g, l_firstColumnBufferedImage, l_index, 0, 0)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_drawImage_4__hOIIN(l_g, l_lastColumnBufferedImage, (l_newWidth - l_index), 0, 0)
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jgetf_y(l_point) > 0) Then
        l_firstRowBufferedImage = jm_getSubimage_4__hIIII(l_bufferedImage, 0, 0, jm_getWidth_0(l_bufferedImage), 1)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_lastRowBufferedImage = jm_getSubimage_4__hIIII(l_bufferedImage, 0, (jm_getHeight_0(l_bufferedImage) - 1), jm_getWidth_0(l_bufferedImage), 1)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(ImagesRatioUtil__uget_logUtil(this), jr_str(jls_fd81c402d8561b1f), this, jr_str(jls_7921903964212cc3))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_index = 0
        jfirst_N71759 = 1
        Repeat
            If (Not jfirst_N71759) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N71759 = 0
            If (Not (l_index < jgetf_y(l_point))) Then
                Exit
            EndIf
            jm_drawImage_4__hOIIN(l_g, l_firstRowBufferedImage, 0, l_index, 0)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_drawImage_4__hOIIN(l_g, l_lastRowBufferedImage, 0, (l_newHeight - l_index), 0)
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_drawImage_6__hOIIIIN(l_g, l_bufferedImage, jgetf_x(l_point), jgetf_y(l_point), jm_getWidth_0(l_bufferedImage), jm_getHeight_0(l_bufferedImage), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_newBufferedImage
    Return 0
    Return 0
End Function
Function ImagesRatioUtil__m_fudge_3__pAID%(this%, p_bufferedImageArray%, p_totalImages%, p_ratio%)
    Local l_bufferedImageArray%, l_totalImages%, l_ratio%, l_end%, l_fudgedBufferedImageArray%
    Local l_index%, jfirst_N72304%
    l_bufferedImageArray = p_bufferedImageArray
    l_totalImages = p_totalImages
    l_ratio = p_ratio
    l_end = l_totalImages
    If (jr_alen(l_bufferedImageArray) < l_totalImages) Then
        l_end = jr_alen(l_bufferedImageArray)
    EndIf
    l_fudgedBufferedImageArray = jr_newArray(l_end)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N72304 = 1
    Repeat
        If (Not jfirst_N72304) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N72304 = 0
        If (Not (l_index < l_end)) Then
            Exit
        EndIf
        jr_aset(l_fudgedBufferedImageArray, l_index, ImagesRatioUtil__u_fudge_2__hOD(this, jr_aget(l_bufferedImageArray, l_index), l_ratio))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_fudgedBufferedImageArray
    Return 0
    Return 0
End Function
; jstr jls_21faca69a68cf55e "Draw some columns to fill in gap"
; jstr jls_682551fcefc3d62b " needed ratio: "
; jstr jls_7921903964212cc3 "fudge"
; jstr jls_8412c690cd51d723 " newWidth: "
; jstr jls_db45dd4de3632c6a " newHeight: "
; jstr jls_fd81c402d8561b1f "Draw some rows to fill in gap"

