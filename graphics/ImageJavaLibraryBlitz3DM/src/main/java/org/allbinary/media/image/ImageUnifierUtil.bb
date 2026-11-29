; jpackage org.allbinary.media.image
; jclass ImageUnifierUtil extends Object
; jfield ImageUnifierUtil logUtil imageUtil
Global ImageUnifierUtil__sinit% = 0
Global ImageUnifierUtil__sv_instance% = 0
Function ImageUnifierUtil__sget_instance%()
    ImageUnifierUtil__clinit()
    Return ImageUnifierUtil__sv_instance
    Return 0
End Function
Function ImageUnifierUtil__sset_instance%(v%)
    ImageUnifierUtil__clinit()
    ImageUnifierUtil__sv_instance = v
    Return v
    Return 0
End Function
Function ImageUnifierUtil__clinit%()
    If (ImageUnifierUtil__sinit <> 0) Then
        Return 0
    EndIf
    ImageUnifierUtil__sinit = 1
    Object__clinit()
    ImageUnifierUtil__sv_instance = ImageUnifierUtil__new_0()
    Return 0
    Return 0
End Function
Function ImageUnifierUtil__initFields%(this%)
    ImageUnifierUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageUnifierUtil__uset_imageUtil(this, ImageUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageUnifierUtil__s_getInstance_0%()
    ImageUnifierUtil__clinit()
    Return ImageUnifierUtil__sget_instance()
    Return 0
    Return 0
End Function
Function ImageUnifierUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageUnifierUtil__initFields(this)
    Return 0
    Return 0
End Function
Function ImageUnifierUtil__new_0%()
    Local this%
    ImageUnifierUtil__clinit()
    this = jnew(jcid_ImageUnifierUtil, jsize_ImageUnifierUtil)
    ImageUnifierUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageUnifierUtil__m_getDefaultConfiguration_0%(this%)
    Local l_ge%, l_gd%
    l_ge = GraphicsEnvironment__s_getLocalGraphicsEnvironment_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_gd = jm_getDefaultScreenDevice_0(l_ge)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_getDefaultConfiguration_0(l_gd)
    Return 0
    Return 0
End Function
Function ImageUnifierUtil__m_getImage_2__pAO%(this%, p_bufferedImageArray%, p_imageUnifierProperties%)
    Local l_bufferedImageArray%, l_imageUnifierProperties%, l_newBufferedImage%, l_commonLabels%
    Local l_g%, l_columnIndex%, l_rowIndex%, l_index%, jfirst_N69965%, jt_0%, jt_1%, l_x%, l_y%
    Local l_totalColumnsMinusOne%
    l_bufferedImageArray = p_bufferedImageArray
    l_imageUnifierProperties = p_imageUnifierProperties
    l_newBufferedImage = jm_create_2__hII(ImageUnifierUtil__uget_imageUtil(this), jm_getWidth_0(l_imageUnifierProperties), jm_getHeight_0(l_imageUnifierProperties))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonLabels = CommonLabels__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(ImageUnifierUtil__uget_logUtil(this), jr_concat(jr_concat(jr_concat(jr_concat(jr_str(jls_c6d808643c7f4284), jgetf_WIDTH_LABEL(l_commonLabels)), jr_strOf(jm_getWidth_0(l_newBufferedImage))), jgetf_HEIGHT_LABEL(l_commonLabels)), jr_strOf(jm_getHeight_0(l_newBufferedImage))), this, jr_str(jls_966fc8a50d2f6ebd))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_g = jm_createGraphics_0(l_newBufferedImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_columnIndex = 0
    l_rowIndex = 0
    l_index = 0
    jfirst_N69965 = 1
    Repeat
        If (Not jfirst_N69965) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N69965 = 0
        If (Not (l_index < jr_alen(l_bufferedImageArray))) Then
            Exit
        EndIf
        jt_1 = jm_intValue_0(jm_getWidth_0(jm_getImageUnifierCell_0(l_imageUnifierProperties)))
        jt_0 = l_columnIndex
        l_columnIndex = l_columnIndex + 1
        l_x = (jt_1 * jt_0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_y = (jm_intValue_0(jm_getHeight_0(jm_getImageUnifierCell_0(l_imageUnifierProperties))) * l_rowIndex)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(ImageUnifierUtil__uget_logUtil(this), jr_concat(jr_concat(jr_concat(jr_concat(jr_concat(jr_str(jls_0b62419497a997a8), jr_strOfLong(l_index)), jr_str(jls_832a26c39ffac7be)), jr_strOfLong(l_x)), jr_str(jls_124b91c92029e836)), jr_strOfLong(l_y)), this, jr_str(jls_966fc8a50d2f6ebd))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_drawImage_6__hOIIIIN(l_g, jr_aget(l_bufferedImageArray, l_index), l_x, l_y, jm_intValue_0(jm_getWidth_0(jm_getImageUnifierCell_0(l_imageUnifierProperties))), jm_intValue_0(jm_getHeight_0(jm_getImageUnifierCell_0(l_imageUnifierProperties))), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_totalColumnsMinusOne = ((jm_intValue_0(jm_getColumns_0(l_imageUnifierProperties)) - 1))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_columnIndex > l_totalColumnsMinusOne) Then
            l_rowIndex = (l_rowIndex + 1)
            l_columnIndex = 0
        EndIf
    Forever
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
; jstr jls_0b62419497a997a8 "Adding Image: "
; jstr jls_124b91c92029e836 " y: "
; jstr jls_832a26c39ffac7be " x: "
; jstr jls_966fc8a50d2f6ebd "getImage"
; jstr jls_c6d808643c7f4284 "Setting Image - "

