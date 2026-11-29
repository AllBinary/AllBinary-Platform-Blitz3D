; jpackage org.allbinary.image
; jclass ImageCache extends ImageCacheBase
; jfield ImageCache tsUtil concurrentImageLoadingProcessor commonStrings commonSeps resourceUtil gameGlobalsFactory gdResources loadNowList loadSoonList loadList loadAfterList lock firstTime totalLoaded progressEnded hasAnyLazyAnimationFactories processor endProcessor LOAD_IMAGE_FOR_ANIMATION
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
    ImageCache__uset_tsUtil(this, TsUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageCache__uset_concurrentImageLoadingProcessor(this, ConcurrentImageLoadingProcessor__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageCache__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageCache__uset_commonSeps(this, CommonSeps__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageCache__uset_resourceUtil(this, ResourceUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageCache__uset_gameGlobalsFactory(this, GameGlobalsFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageCache__uset_gdResources(this, GDResources__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageCache__uset_loadNowList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageCache__uset_loadSoonList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageCache__uset_loadList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageCache__uset_loadAfterList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageCache__uset_lock(this, SynchObject__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageCache__uset_firstTime(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageCache__uset_totalLoaded(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageCache__uset_progressEnded(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageCache__uset_hasAnyLazyAnimationFactories(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageCache__uset_processor(this, FirstProcessor__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageCache__uset_endProcessor(this, Processor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageCache__uset_LOAD_IMAGE_FOR_ANIMATION(this, jr_str(jls_26dec6ab3439096a))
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
Function ImageCache__m_firstProcess_0%(this%)
    Local l_logUtil%, l_isHTML%, jt_0%, l_e%
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_isHTML = J2MEUtil__s_isHTML_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_isHTML <> 0) Then
        ImageCache__uset_processor(this, Processor__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        ImageCache__uset_endProcessor(this, HTMLEndProcessor__new_1(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        ImageCache__uset_processor(this, NotHTMLProcessor__new_1(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        ImageCache__uset_endProcessor(this, NotHTMLEndProcessor__new_1(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        Repeat
            jm_runTask_0(this)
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
            jm_putF_3__hSOS(l_logUtil, jgetf_EXCEPTION(ImageCache__uget_commonStrings(this)), this, jgetf_END_METHOD_NAME(ImageCache__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function ImageCache__m_addListener_1__pO%(this%, p_renderer%)
    Local l_renderer%
    l_renderer = p_renderer
    Return 0
    Return 0
End Function
Function ImageCache__m_waitForLoadNow_0%(this%)
    Local l_abToGBUtil%, l_abCanvas%, jt_0%, jt_1%, jt_2%, jt_3%
    If (ImageCache__uget_firstTime(this) <> 0) Then
        l_abToGBUtil = ABToGBUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_abCanvas = jgetf_abCanvas(l_abToGBUtil)
        Repeat
            jt_2 = (jm_isEmpty_0(ImageCache__uget_loadNowList(this)) <> 0)
            If jt_2 Then
                jt_1 = (jm_isInitialized_0(l_abCanvas) = 0)
                If Not jt_1 Then
                    jt_0 = (jm_isInitialized_0(l_abCanvas) <> 0)
                    If jt_0 Then
                        jt_0 = (ImageCache__uget_hasAnyLazyAnimationFactories(this) <> 0)
                    EndIf
                    jt_1 = (jt_0)
                EndIf
                jt_2 = (jt_1)
            EndIf
            jt_3 = jt_2
            If jt_3 Then
                jt_3 = (ImageCache__uget_progressEnded(this) = 0)
            EndIf
            If Not jt_3 Then Exit
            Thread__s_sleep_1__hI(120)
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
        ImageCache__uset_firstTime(this, 0)
    EndIf
    Return 0
    Return 0
End Function
Function ImageCache__m_loadImageForAnimation_0%(this%)
    Local l_lazyImageRotationAnimation%, l_list%, l_size%, l_progressCanvas%, l_isHTML%, jt_0%
    Local jt_1%
    l_lazyImageRotationAnimation = 0
    If (jm_isEmpty_0(ImageCache__uget_loadNowList(this)) <> 0) Then
        jm_process_0(ImageCache__uget_endProcessor(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_isEmpty_0(ImageCache__uget_loadSoonList(this)) <> 0) Then
            If (jm_isEmpty_0(ImageCache__uget_loadAfterList(this)) <> 0) Then
                If (ImageCache__uget_firstTime(this) <> 0) Then
                ElseIf (jgetf_newCanvas(ImageCache__uget_gameGlobalsFactory(this)) <> 0) Then
                Else
                    jm_loadNextImage_0(this)
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                EndIf
                Return 0
            Else
                l_lazyImageRotationAnimation = jm_get_1__hI(ImageCache__uget_loadAfterList(this), 0)
                If (jexc <> 0) Then
                    Return 0
                EndIf
                If (jm_loadImageForLazyAnimation_1__hO(this, l_lazyImageRotationAnimation) <> 0) Then
                    jm_remove_1__hO(ImageCache__uget_loadAfterList(this), l_lazyImageRotationAnimation)
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                EndIf
            EndIf
        Else
            l_lazyImageRotationAnimation = jm_get_1__hI(ImageCache__uget_loadSoonList(this), 0)
            If (jexc <> 0) Then
                Return 0
            EndIf
            If (jm_loadImageForLazyAnimation_1__hO(this, l_lazyImageRotationAnimation) <> 0) Then
                jm_remove_1__hO(ImageCache__uget_loadSoonList(this), l_lazyImageRotationAnimation)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        EndIf
        Return 0
    EndIf
    l_lazyImageRotationAnimation = jm_get_1__hI(ImageCache__uget_loadNowList(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_loadImageForLazyAnimation_1__hO(this, l_lazyImageRotationAnimation) <> 0) Then
        jm_remove_1__hO(ImageCache__uget_loadNowList(this), l_lazyImageRotationAnimation)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jgetf_layoutIndex(l_lazyImageRotationAnimation) <> 0) Then
            l_list = jm_getAssociated_1__hO(this, l_lazyImageRotationAnimation)
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_size = jm_size_0(l_list)
            If (jexc <> 0) Then
                Return 0
            EndIf
            If (l_size > 0) Then
                jm_addAllList_1__hO(ImageCache__uget_loadSoonList(this), l_list)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        EndIf
        l_progressCanvas = ProgressCanvasFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_isHTML = J2MEUtil__s_isHTML_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jt_1 = (jm_isEmpty_0(ImageCache__uget_loadNowList(this)) <> 0)
        If jt_1 Then
            jt_0 = (l_isHTML = 0)
            If Not jt_0 Then
                jt_0 = (ImageCache__uget_firstTime(this) <> 0)
            EndIf
            jt_1 = (jt_0)
        EndIf
        If jt_1 Then
            jm_endFromInitialLazyLoadingComplete_0(l_progressCanvas)
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            If (jirem(ImageCache__uget_totalLoaded(this), 10) = 0) Then
                jm_addNormalPortion_2__hIS(l_progressCanvas, 1, ImageCache__uget_LOAD_IMAGE_FOR_ANIMATION(this))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function ImageCache__m_loadImages_0%(this%)
    Local jt_0%
    Repeat
        jt_0 = (jm_isEmpty_0(ImageCache__uget_loadList(this)) = 0)
        If Not jt_0 Then
            jt_0 = (jm_isEmpty_0(ImageCache__uget_loadNowList(this)) = 0)
        EndIf
        If Not jt_0 Then Exit
        jm_loadImageForAnimations_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_loadNextImage_0(this)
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
Function ImageCache__m_loadImageForAnimations_0%(this%)
    While (jm_isEmpty_0(ImageCache__uget_loadNowList(this)) = 0)
        jm_loadImageForAnimation_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
    Wend
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageCache__m_loadRemainingAnimations_0%(this%)
    Local jt_0%, l_lazyImageRotationAnimation%
    Repeat
        jt_0 = (jm_isEmpty_0(ImageCache__uget_loadAfterList(this)) = 0)
        If Not jt_0 Then
            jt_0 = (jm_isEmpty_0(ImageCache__uget_loadNowList(this)) = 0)
        EndIf
        If Not jt_0 Then Exit
        While (jm_isEmpty_0(ImageCache__uget_loadNowList(this)) = 0)
            jm_loadImageForAnimation_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
        Wend
        If (jexc <> 0) Then
            Exit
        EndIf
        l_lazyImageRotationAnimation = 0
        If (jm_isEmpty_0(ImageCache__uget_loadAfterList(this)) = 0) Then
            l_lazyImageRotationAnimation = jm_removeAt_1__hI(ImageCache__uget_loadAfterList(this), 0)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (l_lazyImageRotationAnimation <> 0) Then
            jm_loadImageForLazyAnimation_1__hO(this, l_lazyImageRotationAnimation)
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
Function ImageCache__m_loadImageForLazyAnimation_1__pO%(this%, p_lazyImageRotationAnimation%)
    Local l_lazyImageRotationAnimation%, l_image%
    l_lazyImageRotationAnimation = p_lazyImageRotationAnimation
    l_image = jm_getImage_0(jgetf_animationInterfaceFactoryInterface(l_lazyImageRotationAnimation))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_loadImage_1__hO(this, l_image) <> 0) Then
        jm_setRealAnimation_0(l_lazyImageRotationAnimation)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function ImageCache__m_loadNextImage_0%(this%)
    Local l_image%
    l_image = 0
    If (jm_size_0(ImageCache__uget_loadList(this)) = 0) Then
        Return 0
    EndIf
    l_image = jm_removeAt_1__hI(ImageCache__uget_loadList(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_loadImage_1__hO(this, l_image)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageCache__m_loadImage_1__pO%(this%, p_image%)
    Local l_image%, l_key%, l_image2%
    l_image = p_image
    If (jm_isReady_0(l_image) <> 0) Then
        Return 1
    Else
        If (jm_getImage_0(l_image) <> 0) Then
            If (jm_setReady_0(l_image) <> 0) Then
                If (jm_isReady_0(l_image) <> 0) Then
                    ImageCache__uset_totalLoaded(this, (ImageCache__uget_totalLoaded(this) + 1))
                    Return 1
                EndIf
            EndIf
        Else
            l_key = jm_getName_0(l_image)
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_image2 = jm_creatImage_1__hS(this, l_key)
            If (jexc <> 0) Then
                Return 0
            EndIf
            If (jm_isReady_0(l_image2) <> 0) Then
                jm_init_2__hOO(this, l_image, l_image2)
                If (jexc <> 0) Then
                    Return 0
                EndIf
                Return 1
            Else
                jm_setImage_1__hU(l_image, jm_getImage_0(l_image2))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function ImageCache__m_init_2__pOO%(this%, p_image%, p_image2%)
    Local l_image%, l_image2%
    l_image = p_image
    l_image2 = p_image2
    jm_init_1__hU(l_image, jm_getImage_0(l_image2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageCache__m_creatImage_1__pS%(this%, p_key%)
    Local l_key%, l_inputStream%, l_image%
    l_key = p_key
    l_inputStream = jm_getResourceAsStream_1__hS(ImageCache__uget_resourceUtil(this), l_key)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_image = jm_createImageFromInputStream_1__hO(ImageFactory__s_getInstance_0(), l_inputStream)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setName_1__hS(l_image, l_key)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_image
    Return 0
    Return 0
End Function
Function ImageCache__m_get_3__pSII%(this%, p_caller%, p_width%, p_height%)
    Local l_caller%, l_width%, l_height%, l_foundIndex%, l_image%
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
        If (ImageCache__uget_nextIndex(this) > (jr_alen(ImageCache__uget_widths(this)) - 1)) Then
            If (l_foundIndex = ($FFFFFFFF)) Then
                l_foundIndex = ImageCache__uget_nextIndex(this)
                jr_aset(ImageCache__uget_widths(this), ImageCache__uget_nextIndex(this), l_width)
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jr_aset(ImageCache__uget_heights(this), ImageCache__uget_nextIndex(this), l_height)
                If (jexc <> 0) Then
                    Return 0
                EndIf
                ImageCache__uset_nextIndex(this, (ImageCache__uget_nextIndex(this) + 1))
            EndIf
            jm_add_1__hO(jr_aget(ImageCache__uget_listOfList(this), l_foundIndex), l_image)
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
    Local l_key%, l_image%, l_inputStream%, jt_0%, l_e%
    l_key = p_key
    l_image = jm_getImage_1__hO(this, l_key)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_image = NullImage__sget_NULL_IMAGE()) Then
        l_inputStream = 0
        Repeat
            l_image = jm_createImageFromInputStream_2__hOO(this, l_key, l_inputStream)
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
            jm_putF_3__hSOS(ImageCache__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_8f93719c01c8bab8)), jm_toString_1__hO(StringUtil__s_getInstance_0(), l_inputStream))), this, jgetf_GET(ImageCache__uget_commonStrings(this)))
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
            l_image = jm_createImageFromInputStream_2__hOO(this, l_key, l_inputStream)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_2__hOO(ImageCache__uget_hashtable(this), l_key, l_image)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_image
    Return 0
    Return 0
End Function
Function ImageCache__m_getIndex_1__pO%(this%, p_key%)
    Local l_key%, l_gdResources%, l_resourceStringArray%, l_size%, l_index%, jfirst_N99331%
    l_key = p_key
    l_gdResources = GDResources__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_resourceStringArray = jgetf_resourceStringArray(l_gdResources)
    l_size = jr_alen(l_resourceStringArray)
    l_index = 0
    jfirst_N99331 = 1
    Repeat
        If (Not jfirst_N99331) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N99331 = 0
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
    jm_putF_3__hSOS(ImageCache__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_7f09477b7a02e6f5)), jm_toString_1__hO(StringUtil__s_getInstance_0(), l_key))), this, jgetf_RUN(ImageCache__uget_commonStrings(this)))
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
Function ImageCache__m_createImageFromInputStream_2__pOO%(this%, p_key%, p_inputStream%)
    Local l_key%, l_inputStream%, l_gdLazyResources%, l_resourceStringArray%, l_size%, l_index%
    Local jfirst_N99803%, l_width%, l_height%, l_image%
    l_key = p_key
    l_inputStream = p_inputStream
    l_gdLazyResources = GDLazyResources__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_resourceStringArray = jgetf_requiredResourcesBeforeLoadingArray(l_gdLazyResources)
    l_size = jr_alen(l_resourceStringArray)
    l_index = 0
    jfirst_N99803 = 1
    Repeat
        If (Not jfirst_N99803) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N99803 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        If (l_key = jr_aget(l_resourceStringArray, l_index)) Then
            Return jm_creatImage_1__hO(this, l_key)
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_runTask_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = jm_getIndex_1__hO(this, l_key)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_width = jr_aget(jgetf_imageResourceWidthArray(l_gdLazyResources), l_index)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_height = jr_aget(jgetf_imageResourceHeightArray(l_gdLazyResources), l_index)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_image = jm_createImageLater_3__hOII(this, l_key, l_width, l_height)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(ImageCache__uget_loadList(this), l_image)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_image
    Return 0
    Return 0
End Function
Function ImageCache__m_createImageLater_3__pSII%(this%, p_key%, p_width%, p_height%)
    Local l_key%, l_width%, l_height%
    l_key = p_key
    l_width = p_width
    l_height = p_height
    Return Image__s_createImageLater_3__hSII(l_key, l_width, l_height)
    Return 0
    Return 0
End Function
Function ImageCache__m_getAssociated_1__pO%(this%, p_lazyImageRotationAnimation%)
    Local l_lazyImageRotationAnimation%, l_list%, l_lazyImageRotationAnimation2%, l_size%, l_index%
    Local jfirst_N100697%, l_size2%, jfirst_N100955%
    l_lazyImageRotationAnimation = p_lazyImageRotationAnimation
    l_list = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_lazyImageRotationAnimation2 = 0
    l_size = jm_size_0(ImageCache__uget_loadAfterList(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N100697 = 1
    Repeat
        If (Not jfirst_N100697) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N100697 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_lazyImageRotationAnimation2 = jm_get_1__hI(ImageCache__uget_loadAfterList(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jgetf_instanceId(l_lazyImageRotationAnimation2) = jgetf_instanceId(l_lazyImageRotationAnimation)) Then
            jm_add_1__hO(l_list, l_lazyImageRotationAnimation2)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size2 = jm_size_0(l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N100955 = 1
    Repeat
        If (Not jfirst_N100955) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N100955 = 0
        If (Not (l_index < l_size2)) Then
            Exit
        EndIf
        jm_remove_1__hU(ImageCache__uget_loadAfterList(this), jm_get_1__hI(l_list, l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_list
    Return 0
    Return 0
End Function
Function ImageCache__m_add_1__pO%(this%, p_lazyImageRotationAnimation%)
    Local l_lazyImageRotationAnimation%
    l_lazyImageRotationAnimation = p_lazyImageRotationAnimation
    jm_add_1__hO(ImageCache__uget_loadAfterList(this), l_lazyImageRotationAnimation)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageCache__m_insertFirst_1__pO%(this%, p_lazyImageRotationAnimation%)
    Local l_lazyImageRotationAnimation%
    l_lazyImageRotationAnimation = p_lazyImageRotationAnimation
    If (jm_contains_1__hO(ImageCache__uget_loadNowList(this), l_lazyImageRotationAnimation) <> 0) Then
    Else
        jm_add_1__hO(ImageCache__uget_loadNowList(this), l_lazyImageRotationAnimation)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_remove_1__hO(ImageCache__uget_loadAfterList(this), l_lazyImageRotationAnimation)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_runTask_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageCache__m_progressEnded_0%(this%)
    ImageCache__uset_progressEnded(this, 1)
    Return 0
    Return 0
End Function
Function ImageCache__m_runTask_0%(this%)
    jm_process_0(ImageCache__uget_processor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageCache__m_initProgress_0%(this%)
    If (ImageCache__uget_firstTime(this) <> 0) Then
        ImageCache__uset_firstTime(this, 0)
    EndIf
    Return 0
    Return 0
End Function
Function ImageCache__m_isLazy_0%(this%)
    Return 1
    Return 0
    Return 0
End Function
; jclass NotHTMLProcessor extends ImageCacheBase
; jfield NotHTMLProcessor jouter
; jouter NotHTMLProcessor ImageCache
Global NotHTMLProcessor__sinit% = 0
Function NotHTMLProcessor__clinit%()
    If (NotHTMLProcessor__sinit <> 0) Then
        Return 0
    EndIf
    NotHTMLProcessor__sinit = 1
    ImageCacheBase__clinit()
    Return 0
    Return 0
End Function
Function NotHTMLProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function NotHTMLProcessor__init_1%(this%, p_jouter%)
    NotHTMLProcessor__uset_jouter(this, p_jouter)
    ImageCacheBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NotHTMLProcessor__initFields(this)
    Return 0
End Function
Function NotHTMLProcessor__new_1%(p_jouter%)
    Local this%
    NotHTMLProcessor__clinit()
    this = jnew(jcid_NotHTMLProcessor, jsize_NotHTMLProcessor)
    NotHTMLProcessor__init_1(this, p_jouter)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageCache__m_process_0%(this%)
    jm_runTask_0(ImageCache__uget_concurrentImageLoadingProcessor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass NotHTMLEndProcessor extends ImageCacheBase
; jfield NotHTMLEndProcessor jouter
; jouter NotHTMLEndProcessor ImageCache
Global NotHTMLEndProcessor__sinit% = 0
Function NotHTMLEndProcessor__clinit%()
    If (NotHTMLEndProcessor__sinit <> 0) Then
        Return 0
    EndIf
    NotHTMLEndProcessor__sinit = 1
    ImageCacheBase__clinit()
    Return 0
    Return 0
End Function
Function NotHTMLEndProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function NotHTMLEndProcessor__init_1%(this%, p_jouter%)
    NotHTMLEndProcessor__uset_jouter(this, p_jouter)
    ImageCacheBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NotHTMLEndProcessor__initFields(this)
    Return 0
End Function
Function NotHTMLEndProcessor__new_1%(p_jouter%)
    Local this%
    NotHTMLEndProcessor__clinit()
    this = jnew(jcid_NotHTMLEndProcessor, jsize_NotHTMLEndProcessor)
    NotHTMLEndProcessor__init_1(this, p_jouter)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageCache__m_process_0%(this%)
    Local l_progressCanvas%
    l_progressCanvas = ProgressCanvasFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_endIfPaintedSinceStart_0(l_progressCanvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass HTMLEndProcessor extends ImageCacheBase
; jfield HTMLEndProcessor jouter
; jouter HTMLEndProcessor ImageCache
Global HTMLEndProcessor__sinit% = 0
Function HTMLEndProcessor__clinit%()
    If (HTMLEndProcessor__sinit <> 0) Then
        Return 0
    EndIf
    HTMLEndProcessor__sinit = 1
    ImageCacheBase__clinit()
    Return 0
    Return 0
End Function
Function HTMLEndProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function HTMLEndProcessor__init_1%(this%, p_jouter%)
    HTMLEndProcessor__uset_jouter(this, p_jouter)
    ImageCacheBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return HTMLEndProcessor__initFields(this)
    Return 0
End Function
Function HTMLEndProcessor__new_1%(p_jouter%)
    Local this%
    HTMLEndProcessor__clinit()
    this = jnew(jcid_HTMLEndProcessor, jsize_HTMLEndProcessor)
    HTMLEndProcessor__init_1(this, p_jouter)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageCache__m_process_0%(this%)
    Local l_size%, l_progressCanvas%
    l_size = jgetf_currentLayoutRequiredTotal(ImageCache__uget_gdResources(this))
    If (l_size = 0) Then
        l_progressCanvas = ProgressCanvasFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_endIfPaintedSinceStart_0(l_progressCanvas)
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (ImageCache__uget_totalLoaded(this) > jidiv(l_size, 12)) Then
        l_progressCanvas = ProgressCanvasFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_endIfPaintedSinceStart_0(l_progressCanvas)
        If (jexc <> 0) Then
            Return 0
        EndIf
        ImageCache__uset_endProcessor(this, NotHTMLEndProcessor__new_1(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jclass FirstProcessor extends ImageCacheBase
; jfield FirstProcessor jouter
; jouter FirstProcessor ImageCache
Global FirstProcessor__sinit% = 0
Function FirstProcessor__clinit%()
    If (FirstProcessor__sinit <> 0) Then
        Return 0
    EndIf
    FirstProcessor__sinit = 1
    ImageCacheBase__clinit()
    Return 0
    Return 0
End Function
Function FirstProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function FirstProcessor__init_1%(this%, p_jouter%)
    FirstProcessor__uset_jouter(this, p_jouter)
    ImageCacheBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return FirstProcessor__initFields(this)
    Return 0
End Function
Function FirstProcessor__new_1%(p_jouter%)
    Local this%
    FirstProcessor__clinit()
    this = jnew(jcid_FirstProcessor, jsize_FirstProcessor)
    FirstProcessor__init_1(this, p_jouter)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageCache__m_process_0%(this%)
    jm_firstProcess_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_26dec6ab3439096a "Load Image Animation"
; jstr jls_5dcecbc601282db4 "Exception: Trying Again After GC"
; jstr jls_7f09477b7a02e6f5 "unable to find key: "
; jstr jls_8f93719c01c8bab8 "InputStream: "

