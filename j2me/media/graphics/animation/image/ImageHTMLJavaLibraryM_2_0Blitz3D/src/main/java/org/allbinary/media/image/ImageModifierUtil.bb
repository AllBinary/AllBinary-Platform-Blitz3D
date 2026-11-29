; jpackage org.allbinary.media.image
; jclass ImageModifierUtil extends Object
; jfield ImageModifierUtil logUtil commonStrings resourceCallbackStrings playnUtil alphaArray
Global ImageModifierUtil__sinit% = 0
Function ImageModifierUtil__clinit%()
    If (ImageModifierUtil__sinit <> 0) Then
        Return 0
    EndIf
    ImageModifierUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ImageModifierUtil__initFields%(this%)
    ImageModifierUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageModifierUtil__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageModifierUtil__uset_resourceCallbackStrings(this, ResourceCallbackStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageModifierUtil__uset_playnUtil(this, HTMLPlaynUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageModifierUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ImageModifierUtil__initFields(this)
    Return 0
End Function
Function ImageModifierUtil__new_0%()
    Local this%
    ImageModifierUtil__clinit()
    this = jnew(jcid_ImageModifierUtil, jsize_ImageModifierUtil)
    ImageModifierUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageModifierUtil__s_getInstanceOrCreate_0%()
    ImageModifierUtil__clinit()
    Return ImageModifierUtil__new_0()
    Return 0
    Return 0
End Function
Function ImageModifierUtil__m_setColor_4__pOOIO%(this%, p_unusedOriginalImage%, p_image%, p_imageIndex%, p_basicColor%)
    Local l_unusedOriginalImage%, l_image%, l_imageIndex%, l_basicColor%
    l_unusedOriginalImage = p_unusedOriginalImage
    l_image = p_image
    l_imageIndex = p_imageIndex
    l_basicColor = p_basicColor
    Return 0
    Return 0
End Function
Function ImageModifierUtil__m_changeColor_4__pOOIO%(this%, p_unusedOriginalImage%, p_image%, p_imageIndex%, p_basicColor%)
    Local l_unusedOriginalImage%, l_image%, l_imageIndex%, l_basicColor%
    l_unusedOriginalImage = p_unusedOriginalImage
    l_image = p_image
    l_imageIndex = p_imageIndex
    l_basicColor = p_basicColor
    Return 0
    Return 0
End Function
Function ImageModifierUtil__m_setAlpha_4__pOOII%(this%, p_originalImage%, p_image%, p_imageIndex%, p_alpha%)
    Local l_originalImage%, l_image%, l_imageIndex%, l_alpha%, l_alphaF%, l_alphaFloat%
    l_originalImage = p_originalImage
    l_image = p_image
    l_imageIndex = p_imageIndex
    l_alpha = p_alpha
    l_alphaF = jl2d(l_alpha)
    l_alphaFloat = jd((jf(l_alphaF) / jf(1132396544)))
    jm_setAlphaF_4__hOOID(this, l_originalImage, l_image, l_imageIndex, l_alphaFloat)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageModifierUtil__m_setAlphaF_4__pOOID%(this%, p_originalImage%, p_image%, p_imageIndex%, p_alpha%)
    Local l_originalImage%, l_image%, l_imageIndex%, l_alpha%
    l_originalImage = p_originalImage
    l_image = p_image
    l_imageIndex = p_imageIndex
    l_alpha = p_alpha
    If (jr_aget(ImageModifierUtil__uget_alphaArray(this), l_imageIndex) <> 0) Then
        jr_aset(ImageModifierUtil__uget_alphaArray(this), l_imageIndex, 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setAlpha2_4__hOOID(this, l_originalImage, l_image, l_imageIndex, l_alpha)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function ImageModifierUtil__m_setAlpha2_4__pOOID%(this%, p_originalImage%, p_image%, p_imageIndex%, p_alpha%)
    Local l_originalImage%, l_image%, l_imageIndex%, l_alpha%, l_htmlImage%, l_canvasImage%
    Local l_originalPlaynImage%, l_canvas%
    l_originalImage = p_originalImage
    l_image = p_image
    l_imageIndex = p_imageIndex
    l_alpha = p_alpha
    l_htmlImage = l_image
    l_canvasImage = jm_getImage_0(l_htmlImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_originalPlaynImage = jm_getImage_0((l_originalImage))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_canvas = jm_getCanvas_1__hO(ImageModifierUtil__uget_playnUtil(this), l_canvasImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_clear_0(l_canvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setAlpha_1__hD(l_canvas, l_alpha)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_draw_3__hOII(l_canvas, l_originalPlaynImage, 0, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageModifierUtil__m_setAlpha3_2__pOD%(this%, p_image%, p_alpha%)
    Local l_image%, l_alpha%, l_alphaF%, l_alphaFloat%, l_htmlImage%, l_canvasImage%, l_canvas%
    l_image = p_image
    l_alpha = p_alpha
    l_alphaF = l_alpha
    l_alphaFloat = jd((jf(l_alphaF) / jf(1132396544)))
    l_htmlImage = l_image
    l_canvasImage = jm_getImage_0(l_htmlImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_canvas = jm_getCanvas_1__hO(ImageModifierUtil__uget_playnUtil(this), l_canvasImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setAlpha_1__hD(l_canvas, l_alphaFloat)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageModifierUtil__m_getImageArray_1__pA%(this%, p_originalImageArray%)
    Local l_originalImageArray%, l_size%, l_imageArray%, l_index%, jfirst_N79872%
    l_originalImageArray = p_originalImageArray
    l_size = jr_alen(l_originalImageArray)
    ImageModifierUtil__uset_alphaArray(this, jr_newArray(l_size))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_imageArray = jr_newArray(l_size)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N79872 = 1
    Repeat
        If (Not jfirst_N79872) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N79872 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jr_aset(l_imageArray, l_index, jr_aget(l_originalImageArray, l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_handleImage_3__hAIO(this, l_imageArray, l_index, jr_aget(l_originalImageArray, l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_imageArray
    Return 0
    Return 0
End Function
Function ImageModifierUtil__m_handleImage_3__pAIO%(this%, p_imageArray%, p_index%, p_image%)
    Local l_imageArray%, l_index%, l_image%, l_image3%, jt_0%, jt_1%, l_callback%
    l_imageArray = p_imageArray
    l_index = p_index
    l_image = p_image
    l_image3 = jm_getImage_0((l_image))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_image3 <> 0) Then
        jt_0 = (jm_isReady_0(l_image3) <> 0)
        If Not jt_0 Then
            jt_0 = ((jm_width_0(l_image3) + jm_height_0(l_image3)) <= 0)
        EndIf
        jt_1 = jt_0
        If Not jt_1 Then
            jt_1 = (jm_getName_0(l_image) = jgetf_FROM_DATA(ImageModifierUtil__uget_resourceCallbackStrings(this)))
        EndIf
        If jt_1 Then
            jm_copy_4__hAIOO(this, l_imageArray, l_index, l_image, l_image3)
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            l_callback = ImageCopyCallback__new_6(this, this, l_imageArray, l_index, l_image, l_image3)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_addCallback_1__hO(l_image3, l_callback)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    Else
        jm_putF_3__hSOS(ImageModifierUtil__uget_logUtil(this), jr_concat(jgetf_NULL(ImageModifierUtil__uget_resourceCallbackStrings(this)), jr_strOfBool(jm_isMutable_0(l_image))), this, jgetf_HANDLE_IMAGE(ImageModifierUtil__uget_resourceCallbackStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function ImageModifierUtil__m_copy_4__pAIOO%(this%, p_imageArray%, p_index%, p_image%, p_image3%)
    Local l_imageArray%, l_index%, l_image%, l_image3%, l_image2%, l_graphics%, jt_0%, l_e%
    l_imageArray = p_imageArray
    l_index = p_index
    l_image = p_image
    l_image3 = p_image3
    Repeat
        l_image2 = Image__s_createImageWH_2__hII(jm_width_0(l_image3), jm_height_0(l_image3))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_graphics = jm_getGraphics_0(l_image2)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_drawImage_4__hOIII(l_graphics, l_image, 0, 0, Anchor__sget_TOP_LEFT())
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(l_imageArray, l_index, l_image2)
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
        jm_putF_3__hSOS(ImageModifierUtil__uget_logUtil(this), jr_concat(jgetf_EXCEPTION_LABEL(ImageModifierUtil__uget_commonStrings(this)), jgetf_DONE(ImageModifierUtil__uget_resourceCallbackStrings(this))), this, jgetf_HANDLE_IMAGE(ImageModifierUtil__uget_resourceCallbackStrings(this)))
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
Function ImageModifierUtil__m_reset_0%(this%)
    Local l_size%, l_index%, jfirst_N82384%
    l_size = jr_alen(ImageModifierUtil__uget_alphaArray(this))
    l_index = 0
    jfirst_N82384 = 1
    Repeat
        If (Not jfirst_N82384) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N82384 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jr_aset(ImageModifierUtil__uget_alphaArray(this), l_index, 1)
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
; jclass ImageCopyCallback extends Object implements Callback
; jfield ImageCopyCallback jouter imageModifierUtil imageArray index image image3
; jouter ImageCopyCallback ImageModifierUtil
Global ImageCopyCallback__sinit% = 0
Function ImageCopyCallback__clinit%()
    If (ImageCopyCallback__sinit <> 0) Then
        Return 0
    EndIf
    ImageCopyCallback__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ImageCopyCallback__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageModifierUtil__init_5%(this%, p_imageModifierUtil%, p_imageArray%, p_index%, p_image%, p_image3%)
    Local l_imageModifierUtil%, l_imageArray%, l_index%, l_image%, l_image3%
    l_imageModifierUtil = p_imageModifierUtil
    l_imageArray = p_imageArray
    l_index = p_index
    l_image = p_image
    l_image3 = p_image3
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageModifierUtil__initFields(this)
    ImageModifierUtil__uset_imageModifierUtil(this, l_imageModifierUtil)
    ImageModifierUtil__uset_imageArray(this, l_imageArray)
    ImageModifierUtil__uset_index(this, l_index)
    ImageModifierUtil__uset_image(this, l_image)
    ImageModifierUtil__uset_image3(this, l_image3)
    Return 0
    Return 0
End Function
Function ImageModifierUtil__new_5%(p_imageModifierUtil%, p_imageArray%, p_index%, p_image%, p_image3%)
    Local this%
    ImageModifierUtil__clinit()
    this = jnew(jcid_ImageModifierUtil, jsize_ImageModifierUtil)
    ImageModifierUtil__init_5(this, p_imageModifierUtil, p_imageArray, p_index, p_image, p_image3)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageModifierUtil__m_onSuccess_1__pO%(this%, p_resource%)
    Local l_resource%, l_logUtil%, l_resourceCallbackStrings%
    l_resource = p_resource
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_resourceCallbackStrings = jgetf_resourceCallbackStrings(ImageModifierUtil__uget_imageModifierUtil(this))
    jm_putF_3__hSOS(l_logUtil, jr_concat(jgetf_DONE(l_resourceCallbackStrings), jm_getName_0(ImageModifierUtil__uget_image(this))), this, jgetf_HANDLE_IMAGE(l_resourceCallbackStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_copy_4__hAIOO(ImageModifierUtil__uget_imageModifierUtil(this), ImageModifierUtil__uget_imageArray(this), ImageModifierUtil__uget_index(this), ImageModifierUtil__uget_image(this), ImageModifierUtil__uget_image3(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageModifierUtil__m_onFailure_1__pO%(this%, p_e%)
    Local l_e%, l_logUtil%, l_resourceCallbackStrings%
    l_e = p_e
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_resourceCallbackStrings = jgetf_resourceCallbackStrings(ImageModifierUtil__uget_imageModifierUtil(this))
    jm_put_4__hSOSO(l_logUtil, jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jgetf_EXCEPTION_LABEL(jgetf_commonStrings(ImageModifierUtil__uget_imageModifierUtil(this)))), jgetf_ERROR(l_resourceCallbackStrings)), jm_getName_0(ImageModifierUtil__uget_image(this)))), this, jgetf_HANDLE_IMAGE(l_resourceCallbackStrings), l_e)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

