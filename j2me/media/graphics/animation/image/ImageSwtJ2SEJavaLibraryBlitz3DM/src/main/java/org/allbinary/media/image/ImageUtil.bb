; jpackage org.allbinary.media.image
; jclass ImageUtil extends Object
; jfield ImageUtil logUtil commonStrings commonSeps IIOIMAGE_POOL_NAME CREATE_BUFFERED_IMAGE
Global ImageUtil__sinit% = 0
Global ImageUtil__sv_instance% = 0
Function ImageUtil__sget_instance%()
    ImageUtil__clinit()
    Return ImageUtil__sv_instance
    Return 0
End Function
Function ImageUtil__sset_instance%(v%)
    ImageUtil__clinit()
    ImageUtil__sv_instance = v
    Return v
    Return 0
End Function
Function ImageUtil__clinit%()
    If (ImageUtil__sinit <> 0) Then
        Return 0
    EndIf
    ImageUtil__sinit = 1
    Object__clinit()
    ImageUtil__sv_instance = ImageUtil__new_0()
    Return 0
    Return 0
End Function
Function ImageUtil__initFields%(this%)
    ImageUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageUtil__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageUtil__uset_commonSeps(this, CommonSeps__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageUtil__uset_IIOIMAGE_POOL_NAME(this, jr_str(jls_c57e399975c1b53f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageUtil__uset_CREATE_BUFFERED_IMAGE(this, jr_str(jls_4b1d93c1c0fb5db6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageUtil__s_getInstance_0%()
    ImageUtil__clinit()
    Return ImageUtil__sget_instance()
    Return 0
    Return 0
End Function
Function ImageUtil__init_0%(this%)
    Local jt_0%, l_e%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageUtil__initFields(this)
    Repeat
        jm_putF_3__hSOS(ImageUtil__uget_logUtil(this), jgetf_START(ImageUtil__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(ImageUtil__uget_commonStrings(this)))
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
        jm_put_4__hSOSU(ImageUtil__uget_logUtil(this), jgetf_EXCEPTION(ImageUtil__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(ImageUtil__uget_commonStrings(this)), l_e)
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
Function ImageUtil__new_0%()
    Local this%
    ImageUtil__clinit()
    this = jnew(jcid_ImageUtil, jsize_ImageUtil)
    ImageUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageUtil__m_create_2__pII%(this%, p_width%, p_height%)
    Local l_width%, l_height%, l_display%
    l_width = p_width
    l_height = p_height
    l_display = jm_getDisplay_0(BareMain__sget_shell())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return SwtGraphicsImage__new_3(l_display, l_width, l_height)
    Return 0
    Return 0
End Function
Function ImageUtil__m_createBufferedImage_3__pAIZ%(this%, p_bufferedImageArray%, p_percent%, p_scale%)
    Local l_bufferedImageArray%, l_percent%, l_scale%, l_size%, l_scaledBufferedImageArray%
    Local l_bufferedImage%, l_imageData%, l_index%, jfirst_N96644%, l_newWidth%, l_newHeight%
    l_bufferedImageArray = p_bufferedImageArray
    l_percent = p_percent
    l_scale = p_scale
    l_size = jr_alen(l_bufferedImageArray)
    l_scaledBufferedImageArray = jr_newArray(l_size)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_bufferedImage = 0
    l_imageData = 0
    l_index = 0
    jfirst_N96644 = 1
    Repeat
        If (Not jfirst_N96644) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N96644 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_bufferedImage = jr_aget(l_bufferedImageArray, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_imageData = jm_getImageData_0(l_bufferedImage)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_newWidth = (jidiv((jgetf_width(l_imageData) * l_percent), 100))
        l_newHeight = (jidiv((jgetf_height(l_imageData) * l_percent), 100))
        jr_aset(l_scaledBufferedImageArray, l_index, jm_createBufferedImage5_4__hOIIZ__xSwtGraphicsImage_int_int_boolean(this, l_bufferedImage, l_newWidth, l_newHeight, l_scale))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_scaledBufferedImageArray
    Return 0
    Return 0
End Function
Function ImageUtil__m_createBufferedImage2_3__pADZ%(this%, p_bufferedImageArray%, p_percent%, p_scale%)
    Local l_bufferedImageArray%, l_percent%, l_scale%, l_size%, l_scaledBufferedImageArray%
    Local l_bufferedImage%, l_imageData%, l_index%, jfirst_N97319%, l_newWidth%, l_newHeight%
    l_bufferedImageArray = p_bufferedImageArray
    l_percent = p_percent
    l_scale = p_scale
    l_size = jr_alen(l_bufferedImageArray)
    l_scaledBufferedImageArray = jr_newArray(l_size)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_bufferedImage = 0
    l_imageData = 0
    l_index = 0
    jfirst_N97319 = 1
    Repeat
        If (Not jfirst_N97319) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N97319 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_bufferedImage = jr_aget(l_bufferedImageArray, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_imageData = jm_getImageData_0(l_bufferedImage)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_newWidth = jr_d2i((jd((jf(jl2d(jgetf_width(l_imageData))) * jf(l_percent)))))
        l_newHeight = jr_d2i((jd((jf(jl2d(jgetf_height(l_imageData))) * jf(l_percent)))))
        jr_aset(l_scaledBufferedImageArray, l_index, jm_createBufferedImage5_4__hOIIZ__xSwtGraphicsImage_int_int_boolean(this, l_bufferedImage, l_newWidth, l_newHeight, l_scale))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_scaledBufferedImageArray
    Return 0
    Return 0
End Function
Function ImageUtil__m_createBufferedImage3_4__pAIIZ%(this%, p_bufferedImageArray%, p_width%, p_height%, p_scale%)
    Local l_bufferedImageArray%, l_width%, l_height%, l_scale%, l_size%, l_scaledBufferedImageArray%
    Local l_index%, jfirst_N97922%
    l_bufferedImageArray = p_bufferedImageArray
    l_width = p_width
    l_height = p_height
    l_scale = p_scale
    l_size = jr_alen(l_bufferedImageArray)
    l_scaledBufferedImageArray = jr_newArray(l_size)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N97922 = 1
    Repeat
        If (Not jfirst_N97922) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N97922 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jr_aset(l_scaledBufferedImageArray, l_index, jm_createBufferedImage5_4__hOIIZ(this, jr_aget(l_bufferedImageArray, l_index), l_width, l_height, l_scale))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_scaledBufferedImageArray
    Return 0
    Return 0
End Function
Function ImageUtil__m_createBufferedImage4_3__pOII%(this%, p_bufferedImage%, p_newWidth%, p_newHeight%)
    Local l_bufferedImage%, l_newWidth%, l_newHeight%
    l_bufferedImage = p_bufferedImage
    l_newWidth = p_newWidth
    l_newHeight = p_newHeight
    Return jm_createBufferedImage5_4__hOIIZ__xSwtGraphicsImage_int_int_boolean(this, l_bufferedImage, l_newWidth, l_newHeight, 1)
    Return 0
    Return 0
End Function
Function ImageUtil__m_createBufferedImage5_4__pOIIZ%(this%, p_bufferedImage%, p_newWidth%, p_newHeight%, p_scale%)
    Local l_bufferedImage%, l_newWidth%, l_newHeight%, l_scale%
    l_bufferedImage = p_bufferedImage
    l_newWidth = p_newWidth
    l_newHeight = p_newHeight
    l_scale = p_scale
    Return jm_createBufferedImage6_5__hOIIZZ__xSwtGraphicsImage_int_int_boolean_boolean(this, l_bufferedImage, l_newWidth, l_newHeight, l_scale, 0)
    Return 0
    Return 0
End Function
Function ImageUtil__m_createBufferedImage6_5__pOIIZZ%(this%, p_bufferedImage%, p_newWidth%, p_newHeight%, p_scale%, p_allowTranslate%)
    Local l_bufferedImage%, l_newWidth%, l_newHeight%, l_scale%, l_allowTranslate%, l_imageData%
    Local l_width%, l_height%, l_d_newWidth%, l_d_newHeight%, l_widthRatio%, l_heightRatio%
    Local l_ratioX%, l_ratioY%, l_dx%, l_dy%, l_newBufferedImage%, l_gc%, l_affineTransform%
    l_bufferedImage = p_bufferedImage
    l_newWidth = p_newWidth
    l_newHeight = p_newHeight
    l_scale = p_scale
    l_allowTranslate = p_allowTranslate
    l_imageData = jm_getImageData_0(l_bufferedImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_width = jl2d(jgetf_width(l_imageData))
    l_height = jl2d(jgetf_height(l_imageData))
    l_d_newWidth = jl2d(l_newWidth)
    l_d_newHeight = jl2d(l_newHeight)
    l_widthRatio = jd((jf(l_d_newWidth) / jf(l_width)))
    l_heightRatio = jd((jf(l_d_newHeight) / jf(l_height)))
    l_ratioX = 1065353216
    l_ratioY = 1065353216
    If (l_scale <> 0) Then
        l_ratioX = l_widthRatio
        l_ratioY = l_heightRatio
    EndIf
    jm_putF_3__hSOS(ImageUtil__uget_logUtil(this), jm_toString_0(jm_appendfloat_1__hD(jm_append_1__hS(jm_appendfloat_1__hD(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(jm_appendfloat_1__hD(jm_append_1__hS(jm_appendfloat_1__hD(StringMaker__new_0(), l_width), jgetf_FORWARD_SLASH(ImageUtil__uget_commonSeps(this))), l_height), jgetf_COLON(ImageUtil__uget_commonSeps(this))), l_newWidth), jgetf_FORWARD_SLASH(ImageUtil__uget_commonSeps(this))), l_newHeight), jgetf_COLON(ImageUtil__uget_commonSeps(this))), l_widthRatio), jgetf_FORWARD_SLASH(ImageUtil__uget_commonSeps(this))), l_heightRatio)), this, ImageUtil__uget_CREATE_BUFFERED_IMAGE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_dx = 0
    l_dy = 0
    If ((l_scale = 0) And (l_allowTranslate <> 0)) Then
        l_dx = jd((jf((jd((jf(jl2d(l_newWidth)) - jf(l_width))))) / jf(1073741824)))
        l_dy = jd((jf((jd((jf(jl2d(l_newHeight)) - jf(l_height))))) / jf(1073741824)))
        jm_putF_3__hSOS(ImageUtil__uget_logUtil(this), jm_toString_0(jm_appendfloat_1__hD(jm_append_1__hS(jm_appendfloat_1__hD(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_5a594a76bd5cf341)), l_dx), jr_str(jls_269d629d502ef1e4)), l_dy)), this, ImageUtil__uget_CREATE_BUFFERED_IMAGE(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_newBufferedImage = SwtGraphicsImage__new_3(jm_getDisplay_0(BareMain__sget_shell()), l_newWidth, l_newHeight)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_gc = GC__new_1(l_newBufferedImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_affineTransform = Transform__new_1(jm_getDevice_0(l_gc))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_scale_2__hDD(l_affineTransform, l_ratioX, l_ratioY)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_translate_2__hDD(l_affineTransform, l_dx, l_dy)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTransform_1__hO__xTransform(l_gc, l_affineTransform)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setAntialias_1__hI(l_gc, SWT__sget_ON())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setInterpolation_1__hI(l_gc, SWT__sget_HIGH())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawImage_9__hOIIUUIIII(l_gc, l_bufferedImage, 0, 0, jgetf_width(jm_getBounds_0(l_bufferedImage)), jgetf_height(jm_getBounds_0(l_bufferedImage)), 0, 0, l_newWidth, l_newHeight)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_dispose_0(l_gc)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_newBufferedImage
    Return 0
    Return 0
End Function
Function ImageUtil__m_drawTransformedImage_6__pOOIIII%(this%, p_image%, p_parent%, p_dx%, p_dy%, p_width%, p_height%)
    Local l_image%, l_parent%, l_dx%, l_dy%, l_width%, l_height%, l_imageCanvas%
    l_image = p_image
    l_parent = p_parent
    l_dx = p_dx
    l_dy = p_dy
    l_width = p_width
    l_height = p_height
    l_imageCanvas = SwtWidgetsCanvas__new_2(l_parent, SWT__sget_NONE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addPaintListener_1__hO__xPaintListener(l_imageCanvas, ImageUtil_1__new_6(this, l_dx, l_dy, l_image, l_width, l_height))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_imageCanvas
    Return 0
    Return 0
End Function
Function ImageUtil__m_toString_1__pO%(this%, p_bufferedImage%)
    Local l_bufferedImage%, l_commonLabels%, l_stringBuffer%, l_imageData%
    l_bufferedImage = p_bufferedImage
    l_commonLabels = CommonLabels__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_imageData = jm_getImageData_0(l_bufferedImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_9cc2fbf3435a3448))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_WIDTH_LABEL(l_commonLabels))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jgetf_width(l_imageData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_HEIGHT_LABEL(l_commonLabels))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jgetf_height(l_imageData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_88e2548255c473af))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jgetf_type(l_imageData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jclass ImageUtil_1 extends PaintListener
; jfield ImageUtil_1 jouter c_dx c_dy c_image c_width c_height
; jouter ImageUtil_1 ImageUtil
Function ImageUtil_1__clinit%()
    Return 0
    Return 0
End Function
Function ImageUtil_1__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageUtil_1__new_6%(p_jouter%, p_c_dx%, p_c_dy%, p_c_image%, p_c_width%, p_c_height%)
    Local this%
    this = jnew(jcid_ImageUtil_1, jsize_ImageUtil_1)
    ImageUtil_1__uset_jouter(this, p_jouter)
    ImageUtil_1__uset_c_dx(this, p_c_dx)
    ImageUtil_1__uset_c_dy(this, p_c_dy)
    ImageUtil_1__uset_c_image(this, p_c_image)
    ImageUtil_1__uset_c_width(this, p_c_width)
    ImageUtil_1__uset_c_height(this, p_c_height)
    PaintListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageUtil_1__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageUtil_1__m_paintControl_1__pO%(this%, p_event%)
    Local l_event%, l_gc%, l_affineTransform%
    l_event = p_event
    l_gc = jgetf_gc(l_event)
    l_affineTransform = Transform__new_1(jm_getDevice_0(l_gc))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_translate_2__hII(l_affineTransform, ImageUtil_1__uget_c_dx(this), ImageUtil_1__uget_c_dy(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setAntialias_1__hI(l_gc, SWT__sget_ON())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setInterpolation_1__hI(l_gc, SWT__sget_HIGH())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawImage_9__hOIIUUIIII(l_gc, ImageUtil_1__uget_c_image(this), 0, 0, jgetf_width(jm_getBounds_0(ImageUtil_1__uget_c_image(this))), jgetf_height(jm_getBounds_0(ImageUtil_1__uget_c_image(this))), 0, 0, ImageUtil_1__uget_c_width(this), ImageUtil_1__uget_c_height(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_269d629d502ef1e4 " dy: "
; jstr jls_4b1d93c1c0fb5db6 "createBufferedImage"
; jstr jls_5a594a76bd5cf341 "Translate dx: "
; jstr jls_88e2548255c473af " Type: "
; jstr jls_9cc2fbf3435a3448 " org.eclipse.swt.graphics.Image: "
; jstr jls_c57e399975c1b53f "IIOIMAGE_POOL_NAME"

