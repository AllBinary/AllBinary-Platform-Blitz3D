; jpackage org.allbinary.media.image
; jclass MirrorImageUtil extends Object
; jfield MirrorImageUtil logUtil imageUtil
Global MirrorImageUtil__sinit% = 0
Global MirrorImageUtil__sv_instance% = 0
Function MirrorImageUtil__sget_instance%()
    MirrorImageUtil__clinit()
    Return MirrorImageUtil__sv_instance
    Return 0
End Function
Function MirrorImageUtil__sset_instance%(v%)
    MirrorImageUtil__clinit()
    MirrorImageUtil__sv_instance = v
    Return v
    Return 0
End Function
Function MirrorImageUtil__clinit%()
    If (MirrorImageUtil__sinit <> 0) Then
        Return 0
    EndIf
    MirrorImageUtil__sinit = 1
    Object__clinit()
    MirrorImageUtil__sv_instance = MirrorImageUtil__new_0()
    Return 0
    Return 0
End Function
Function MirrorImageUtil__initFields%(this%)
    MirrorImageUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MirrorImageUtil__uset_imageUtil(this, ImageUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MirrorImageUtil__s_getInstance_0%()
    MirrorImageUtil__clinit()
    Return MirrorImageUtil__sget_instance()
    Return 0
    Return 0
End Function
Function MirrorImageUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MirrorImageUtil__initFields(this)
    Return 0
    Return 0
End Function
Function MirrorImageUtil__new_0%()
    Local this%
    MirrorImageUtil__clinit()
    this = jnew(jcid_MirrorImageUtil, jsize_MirrorImageUtil)
    MirrorImageUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MirrorImageUtil__m_getImage_3__pOZZ%(this%, p_bufferedImage%, p_verticle%, p_horizontal%)
    Local l_bufferedImage%, l_verticle%, l_horizontal%, l_newBufferedImage%, l_g%, l_tx%, l_op%
    l_bufferedImage = p_bufferedImage
    l_verticle = p_verticle
    l_horizontal = p_horizontal
    jm_putF_3__hSOS(MirrorImageUtil__uget_logUtil(this), jr_str(jls_c2efe4bbd13e6cb0), this, jr_str(jls_966fc8a50d2f6ebd))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_newBufferedImage = jm_create_2__hUU(MirrorImageUtil__uget_imageUtil(this), jm_getWidth_1__hN(l_bufferedImage, 0), jm_getHeight_1__hN(l_bufferedImage, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_g = jm_createGraphics_0(l_newBufferedImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_verticle <> 0) Then
        l_tx = AffineTransform__s_getScaleInstance_2__hII(1, ($FFFFFFFF))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_translate_2__hIU(l_tx, 0, (0 - jm_getHeight_1__hN(l_bufferedImage, 0)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_op = AffineTransformOp__new_2(l_tx, AffineTransformOp__sget_TYPE_NEAREST_NEIGHBOR())
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_bufferedImage = jm_filter_2__hON(l_op, l_bufferedImage, 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (l_horizontal <> 0) Then
        l_tx = AffineTransform__s_getScaleInstance_2__hII(($FFFFFFFF), 1)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_translate_2__hUI(l_tx, (0 - jm_getWidth_1__hN(l_bufferedImage, 0)), 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_op = AffineTransformOp__new_2(l_tx, AffineTransformOp__sget_TYPE_NEAREST_NEIGHBOR())
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_bufferedImage = jm_filter_2__hON(l_op, l_bufferedImage, 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_drawImage_6__hOIIUUN(l_g, l_bufferedImage, 0, 0, jm_getWidth_1__hN(l_bufferedImage, 0), jm_getHeight_1__hN(l_bufferedImage, 0), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_dispose_0(l_g)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_newBufferedImage
    Return 0
    Return 0
End Function
Function MirrorImageUtil__m_getImages_3__pOZZ%(this%, p_bufferedImage%, p_verticle%, p_horizontal%)
    Local l_bufferedImage%, l_verticle%, l_horizontal%, l_width%, l_height%, l_cellHeight%, l_cellWidth%
    Local l_numberOfFramesPerOrientation%, l_numberOfFrames%, l_bufferedImageArray%, l_y%, l_index%
    Local jfirst_N70448%, l_x%, jfirst_N70646%
    l_bufferedImage = p_bufferedImage
    l_verticle = p_verticle
    l_horizontal = p_horizontal
    l_width = jm_getWidth_0(l_bufferedImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_height = jm_getHeight_0(l_bufferedImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_cellHeight = l_height
    l_cellWidth = l_height
    l_numberOfFramesPerOrientation = jidiv(l_width, l_cellWidth)
    l_numberOfFrames = l_numberOfFramesPerOrientation
    If (l_verticle <> 0) Then
        l_numberOfFrames = (l_numberOfFrames * 2)
    EndIf
    If (l_horizontal <> 0) Then
        l_numberOfFrames = (l_numberOfFrames * 2)
    EndIf
    jm_putF_3__hSOS(MirrorImageUtil__uget_logUtil(this), jr_concat(jr_concat(jr_concat(jr_str(jls_f9511f38589a4cbc), jr_strOfLong(l_numberOfFramesPerOrientation)), jr_str(jls_ab06fd58edd7ce26)), jr_strOfLong(l_numberOfFrames)), this, jr_str(jls_b80041aca0b9ef77))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_bufferedImageArray = jr_newArray(l_numberOfFrames)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_y = 0
    l_index = 0
    jfirst_N70448 = 1
    Repeat
        If (Not jfirst_N70448) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N70448 = 0
        If (Not (l_index < l_numberOfFramesPerOrientation)) Then
            Exit
        EndIf
        l_x = (l_index * l_cellWidth)
        jr_aset(l_bufferedImageArray, l_index, jm_getSubimage_4__hIIII(l_bufferedImage, l_x, l_y, l_cellWidth, l_cellHeight))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N70646 = 1
    Repeat
        If (Not jfirst_N70646) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N70646 = 0
        If (Not (l_index < l_numberOfFramesPerOrientation)) Then
            Exit
        EndIf
        jr_aset(l_bufferedImageArray, (l_index + l_numberOfFramesPerOrientation), jm_getImage_3__hOZZ(this, jr_aget(l_bufferedImageArray, l_index), l_verticle, l_horizontal))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_bufferedImageArray
    Return 0
    Return 0
End Function
; jstr jls_966fc8a50d2f6ebd "getImage"
; jstr jls_ab06fd58edd7ce26 " numberOfFrames: "
; jstr jls_b80041aca0b9ef77 "getImages"
; jstr jls_c2efe4bbd13e6cb0 "Starting"
; jstr jls_f9511f38589a4cbc "numberOfFramesPerOrientation: "

