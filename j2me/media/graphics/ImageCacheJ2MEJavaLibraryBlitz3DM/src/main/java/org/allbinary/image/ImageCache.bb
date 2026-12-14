; jpackage org.allbinary.image
; jclass ImageCache extends ImageCacheBase
; jfield ImageCache commonStrings tsUtil
Global ImageCache__sinit% = 0
Global ImageCache__sv_NULL_IMAGE_CACHE% = 0
Function ImageCache__sget_NULL_IMAGE_CACHE%()
    ImageCache__clinit()
    Return ImageCache__sv_NULL_IMAGE_CACHE
    Return 0
End Function
Function ImageCache__sset_NULL_IMAGE_CACHE%(v%)
    ImageCache__clinit()
    ImageCache__sv_NULL_IMAGE_CACHE = v
    Return v
    Return 0
End Function
Function ImageCache__clinit%()
    If (ImageCache__sinit <> 0) Then
        Return 0
    EndIf
    ImageCache__sinit = 1
    ImageCacheBase__clinit()
    ImageCache__sv_NULL_IMAGE_CACHE = ImageCache__new_0()
    Return 0
    Return 0
End Function
Function ImageCache__initFields%(this%)
    ImageCache__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageCache__uset_tsUtil(this, TsUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageCache__init_0%(this%)
    ImageCacheBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageCache__initFields(this)
    Return 0
    Return 0
End Function
Function ImageCache__new_0%()
    Local this%
    ImageCache__clinit()
    this = jnew(jcid_ImageCache, jsize_ImageCache)
    ImageCache__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageCache__m_addListener_1__pO%(this%, p_renderer%)
    Local l_renderer%
    l_renderer = p_renderer
    Return 0
    Return 0
End Function
Function ImageCache__m_getIndex_1__pO%(this%, p_key%)
    Local l_key%, l_gdResources%, l_resourceStringArray%, l_size%, l_index%, jfirst_N75556%
    l_key = p_key
    l_gdResources = GDResources__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_resourceStringArray = jgetf_resourceStringArray(l_gdResources)
    l_size = jr_alen(l_resourceStringArray)
    l_index = 0
    jfirst_N75556 = 1
    Repeat
        If (Not jfirst_N75556) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N75556 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        If (jr_aget(l_resourceStringArray, l_index) = l_key) Then
            Return l_index
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(ImageCache__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_7f09477b7a02e6f5)), jm_toString_1__hO__xAny(StringUtil__s_getInstance_0(), l_key))), this, jgetf_RUN(ImageCache__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageCache__m_get_3__pSII%(this%, p_caller%, p_width%, p_height%)
    Local l_caller%, l_width%, l_height%, l_foundIndex%, l_image%, l_widths%
    l_caller = p_caller
    l_width = p_width
    l_height = p_height
    l_foundIndex = jm_getIndexWH_2__hII(this, l_width, l_height)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_image = jm_getFromAvailable_3__hIII(this, l_foundIndex, l_width, l_height)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_image = NullImage__sget_NULL_IMAGE()) Then
        ImageCache__uset_volume(this, (ImageCache__uget_volume(this) + (l_width * l_height)))
        If (ImageCache__uget_volume(this) > 32000) Then
            jm_gc_0(ImageCache__uget_tsUtil(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
            ImageCache__uset_volume(this, 0)
        EndIf
        l_image = jm_createImage_3__hSII(this, l_caller, l_width, l_height)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_widths = ImageCache__uget_widths(this)
        If (ImageCache__uget_nextIndex(this) > (jr_alen(l_widths) - 1)) Then
            If (l_foundIndex = ($FFFFFFFF)) Then
                l_foundIndex = ImageCache__uget_nextIndex(this)
                jr_aset(l_widths, ImageCache__uget_nextIndex(this), l_width)
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jr_aset(ImageCache__uget_heights(this), ImageCache__uget_nextIndex(this), l_height)
                If (jexc <> 0) Then
                    Return 0
                EndIf
                ImageCache__uset_nextIndex(this, (ImageCache__uget_nextIndex(this) + 1))
            EndIf
            jm_add_1__hO__xImage(jr_aget(ImageCache__uget_listOfList(this), l_foundIndex), l_image)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return l_image
    Return 0
    Return 0
End Function
Function ImageCache__m_getWithKey_1__pO%(this%, p_key%)
    Local l_key%, l_image%, l_resourceUtil%, l_resourceInputStream%, jt_0%, l_e%
    l_key = p_key
    l_image = jm_getImage_1__hO__xAny(this, l_key)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_image = NullImage__sget_NULL_IMAGE()) Then
        l_resourceUtil = ResourceUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_resourceInputStream = jm_getResourceAsStream_1__hO__xString(l_resourceUtil, l_key)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_resourceInputStream = 0) Then
            jthrow(RuntimeException__new_1(jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_bb796730d8e2dc15)), jm_toString_1__hO__xAny(StringUtil__s_getInstance_0(), l_key)))))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Repeat
            l_image = jm_createImageFromInputStream_2__hOO__xAny_InputStream(this, l_key, l_resourceInputStream)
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
            jm_put_4__hSOSU(ImageCache__uget_logUtil(this), jr_str(jls_5dcecbc601282db4), this, jgetf_GET(ImageCache__uget_commonStrings(this)), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_putF_3__hSOS(ImageCache__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_8f93719c01c8bab8)), jm_toString_1__hO__xInputStream(StringUtil__s_getInstance_0(), l_resourceInputStream))), this, jgetf_GET(ImageCache__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_gc_0(ImageCache__uget_tsUtil(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_gc_0(ImageCache__uget_tsUtil(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_putF_3__hSOS(ImageCache__uget_logUtil(this), Memory__s_getInfo_0(), this, jgetf_GET(ImageCache__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Return 0
            EndIf
            Thread__s_sleep_1__hI(100)
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_image = jm_createImageFromInputStream_2__hOO__xAny_InputStream(this, l_key, l_resourceInputStream)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (J2MEUtil__s_isHTML_0() <> 0) Then
        Else
            jm_close_0(l_resourceInputStream)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jm_put_2__hOO__xAny_Image(ImageCache__uget_hashtable(this), l_key, l_image)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_image
    Return 0
    Return 0
End Function
Function ImageCache__m_loadImageForAnimation_0%(this%)
    Return 0
    Return 0
End Function
Function ImageCache__m_progressEnded_0%(this%)
    Return 0
    Return 0
End Function
Function ImageCache__m_runTask_0%(this%)
    Return 0
    Return 0
End Function
Function ImageCache__m_isLazy_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
; jstr jls_5dcecbc601282db4 "Exception: Trying Again After GC"
; jstr jls_7f09477b7a02e6f5 "unable to find key: "
; jstr jls_8f93719c01c8bab8 "InputStream: "
; jstr jls_bb796730d8e2dc15 "Image resource is not available for key: "

