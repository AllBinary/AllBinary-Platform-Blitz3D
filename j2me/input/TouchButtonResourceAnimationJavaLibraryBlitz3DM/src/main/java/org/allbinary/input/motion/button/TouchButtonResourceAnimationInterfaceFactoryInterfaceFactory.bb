; jpackage org.allbinary.input.motion.button
; jclass TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory extends BaseResourceAnimationInterfaceFactoryInterfaceFactory
Global TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__sinit% = 0
Function TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__clinit%()
    If (TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__sinit <> 0) Then
        Return 0
    EndIf
    TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__sinit = 1
    BaseResourceAnimationInterfaceFactoryInterfaceFactory__clinit()
    Return 0
    Return 0
End Function
Function TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__s_createFactory_0%()
    TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__clinit()
    Return TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__new_1(jr_str(jls_44d46de6809af66a))
    Return 0
    Return 0
End Function
Function TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__init_1%(this%, p_name%)
    Local l_name%
    l_name = p_name
    BaseResourceAnimationInterfaceFactoryInterfaceFactory__init_4(this, l_name, jm_createHashtable_0(StdUtil__s_getInstance_0()), jm_createHashtable_0(StdUtil__s_getInstance_0()), jm_createHashtable_0(StdUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__initFields(this)
    Return 0
    Return 0
End Function
Function TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__new_1%(p_name%)
    Local this%
    TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__clinit()
    this = jnew(jcid_TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory, jsize_TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory)
    TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__init_1(this, p_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__m_init_1__pI%(this%, p_level%)
    Local l_level%
    l_level = p_level
    jm_initImageCache_2__hUI(this, ImageCacheFactory__s_getInstance_0(), l_level)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__m_initImageCache_2__pOI%(this%, p_imageCache%, p_level%)
    Local l_imageCache%, l_level%, l_portion%, l_loadingString%, l_index%, l_progressCanvas%
    Local jt_0%, jt_1%, jt_2%, jt_3%, l_touchButtonBlankResource%, l_touchButtonGenericActionResource%
    Local l_touchButtonStartResource%, l_touchButtonUpResource%, l_touchButtonDownResource%
    Local l_touchButtonTurnLeftResource%, l_touchButtonTurnRightResource%, l_touchButtonStrafeLeftResource%
    Local l_touchButtonStrafeRightResource%, l_touchButtonBlankResourceImage%, l_touchButtonGenericActionResourceImage%
    Local l_touchButtonStartResourceImage%, l_touchButtonUpResourceImage%, l_touchButtonDownResourceImage%
    Local l_touchButtonTurnLeftResourceImage%, l_touchButtonTurnRightResourceImage%, l_touchButtonStrafeLeftResourceImage%
    Local l_touchButtonStrafeRightResourceImage%, l_nullAnimationFactory%, jt_4%, jt_5%, jt_6%
    Local jt_7%, l_imageCompleteUtil%, jt_8%, jt_9%, jt_10%, jt_11%, jt_12%, jt_13%, jt_14%
    Local jt_15%, jt_16%, jt_17%, jt_18%, jt_19%, jt_20%, jt_21%, jt_22%, jt_23%, jt_24%, jt_25%
    Local jt_26%, jt_27%, jt_28%, jt_29%, jt_30%, jt_31%, jt_32%, jt_33%, jt_34%, jt_35%, jt_36%
    Local jt_37%, jt_38%, jt_39%, jt_40%, jt_41%, jt_42%, jt_43%, l_touchButtonStartHintResource%
    l_imageCache = p_imageCache
    l_level = p_level
    If (jm_isInitialized_0(this) <> 0) Then
        Return 0
    EndIf
    l_portion = 140
    l_loadingString = jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jm_toString_0(this)), jr_str(jls_c9888cb764abc5c3)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    l_progressCanvas = ProgressCanvasFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_1 = l_progressCanvas
    jt_2 = l_portion
    jt_3 = l_loadingString
    jt_0 = l_index
    l_index = l_index + 1
    jm_addPortion_3__hISI(jt_1, jt_2, jt_3, jt_0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_touchButtonBlankResource = TouchButtonBlankResource__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_touchButtonGenericActionResource = TouchButtonGenericActionResource__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_touchButtonStartResource = TouchButtonStartResource__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_touchButtonUpResource = TouchButtonUpResource__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_touchButtonDownResource = TouchButtonDownResource__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_touchButtonTurnLeftResource = TouchButtonTurnLeftResource__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_touchButtonTurnRightResource = TouchButtonTurnRightResource__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_touchButtonStrafeLeftResource = TouchButtonStrafeLeftResource__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_touchButtonStrafeRightResource = TouchButtonStrafeRightResource__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_touchButtonBlankResourceImage = jm_getWithKey_1__hS(l_imageCache, jgetf_RESOURCE(l_touchButtonBlankResource))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_touchButtonGenericActionResourceImage = jm_getWithKey_1__hS(l_imageCache, jgetf_RESOURCE(l_touchButtonGenericActionResource))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_touchButtonStartResourceImage = jm_getWithKey_1__hS(l_imageCache, jgetf_RESOURCE(l_touchButtonStartResource))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_touchButtonUpResourceImage = jm_getWithKey_1__hS(l_imageCache, jgetf_RESOURCE(l_touchButtonUpResource))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_touchButtonDownResourceImage = jm_getWithKey_1__hS(l_imageCache, jgetf_RESOURCE(l_touchButtonDownResource))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_touchButtonTurnLeftResourceImage = jm_getWithKey_1__hS(l_imageCache, jgetf_RESOURCE(l_touchButtonTurnLeftResource))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_touchButtonTurnRightResourceImage = jm_getWithKey_1__hS(l_imageCache, jgetf_RESOURCE(l_touchButtonTurnRightResource))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_touchButtonStrafeLeftResourceImage = jm_getWithKey_1__hS(l_imageCache, jgetf_RESOURCE(l_touchButtonStrafeLeftResource))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_touchButtonStrafeRightResourceImage = jm_getWithKey_1__hS(l_imageCache, jgetf_RESOURCE(l_touchButtonStrafeRightResource))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_nullAnimationFactory = NullAnimationFactory__s_getFactoryInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isOverScan_0(jm_getOperatingSystemInstance_0(OperatingSystemFactory__s_getInstance_0())) <> 0) Then
        jm_getWithKey_1__hS(l_imageCache, jgetf_HINT(TouchButtonStartResource__s_getInstance_0()))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jt_5 = l_progressCanvas
    jt_6 = l_portion
    jt_7 = l_loadingString
    jt_4 = l_index
    l_index = l_index + 1
    jm_addPortion_3__hISI(jt_5, jt_6, jt_7, jt_4)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_imageCompleteUtil = ImageCompleteUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_9 = l_progressCanvas
    jt_10 = l_portion
    jt_11 = l_loadingString
    jt_8 = l_index
    l_index = l_index + 1
    jm_addPortion_3__hISI(jt_9, jt_10, jt_11, jt_8)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_waitForImage_2__hOS__xImage_String(l_imageCompleteUtil, l_touchButtonBlankResourceImage, jgetf_RESOURCE(l_touchButtonBlankResource))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hSU(this, jgetf_RESOURCE(l_touchButtonBlankResource), OneRowSpriteIndexedAnimationFactory__s_createFactory_2__hOU(l_touchButtonBlankResourceImage, AnimationBehaviorFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hSO__xString_NullAnimationFactory(this, jgetf_HINT(l_touchButtonBlankResource), l_nullAnimationFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_13 = l_progressCanvas
    jt_14 = l_portion
    jt_15 = l_loadingString
    jt_12 = l_index
    l_index = l_index + 1
    jm_addPortion_3__hISI(jt_13, jt_14, jt_15, jt_12)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_waitForImage_2__hOS__xImage_String(l_imageCompleteUtil, l_touchButtonGenericActionResourceImage, jgetf_RESOURCE(l_touchButtonGenericActionResource))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hSU(this, jgetf_RESOURCE(l_touchButtonGenericActionResource), OneRowSpriteIndexedAnimationFactory__s_createFactory_2__hOU(l_touchButtonGenericActionResourceImage, AnimationBehaviorFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hSO__xString_NullAnimationFactory(this, jgetf_HINT(l_touchButtonGenericActionResource), l_nullAnimationFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_17 = l_progressCanvas
    jt_18 = l_portion
    jt_19 = l_loadingString
    jt_16 = l_index
    l_index = l_index + 1
    jm_addPortion_3__hISI(jt_17, jt_18, jt_19, jt_16)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_waitForImage_2__hOS__xImage_String(l_imageCompleteUtil, l_touchButtonStartResourceImage, jgetf_RESOURCE(l_touchButtonStartResource))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hSU(this, jgetf_RESOURCE(l_touchButtonStartResource), OneRowSpriteIndexedAnimationFactory__s_createFactory_2__hOU(l_touchButtonStartResourceImage, AnimationBehaviorFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_21 = l_progressCanvas
    jt_22 = l_portion
    jt_23 = l_loadingString
    jt_20 = l_index
    l_index = l_index + 1
    jm_addPortion_3__hISI(jt_21, jt_22, jt_23, jt_20)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_waitForImage_2__hOS__xImage_String(l_imageCompleteUtil, l_touchButtonUpResourceImage, jgetf_RESOURCE(l_touchButtonUpResource))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hSU(this, jgetf_RESOURCE(l_touchButtonUpResource), OneRowSpriteIndexedAnimationFactory__s_createFactory_2__hOU(l_touchButtonUpResourceImage, AnimationBehaviorFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hSO__xString_NullAnimationFactory(this, jgetf_HINT(l_touchButtonUpResource), l_nullAnimationFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_25 = l_progressCanvas
    jt_26 = l_portion
    jt_27 = l_loadingString
    jt_24 = l_index
    l_index = l_index + 1
    jm_addPortion_3__hISI(jt_25, jt_26, jt_27, jt_24)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_waitForImage_2__hOS__xImage_String(l_imageCompleteUtil, l_touchButtonDownResourceImage, jgetf_RESOURCE(l_touchButtonDownResource))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hSU(this, jgetf_RESOURCE(l_touchButtonDownResource), OneRowSpriteIndexedAnimationFactory__s_createFactory_2__hOU(l_touchButtonDownResourceImage, AnimationBehaviorFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hSO__xString_NullAnimationFactory(this, jgetf_HINT(l_touchButtonDownResource), l_nullAnimationFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_29 = l_progressCanvas
    jt_30 = l_portion
    jt_31 = l_loadingString
    jt_28 = l_index
    l_index = l_index + 1
    jm_addPortion_3__hISI(jt_29, jt_30, jt_31, jt_28)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_waitForImage_2__hOS__xImage_String(l_imageCompleteUtil, l_touchButtonTurnLeftResourceImage, jgetf_RESOURCE(l_touchButtonTurnLeftResource))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hSU(this, jgetf_RESOURCE(l_touchButtonTurnLeftResource), OneRowSpriteIndexedAnimationFactory__s_createFactory_2__hOU(l_touchButtonTurnLeftResourceImage, AnimationBehaviorFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hSO__xString_NullAnimationFactory(this, jgetf_HINT(l_touchButtonTurnLeftResource), l_nullAnimationFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_33 = l_progressCanvas
    jt_34 = l_portion
    jt_35 = l_loadingString
    jt_32 = l_index
    l_index = l_index + 1
    jm_addPortion_3__hISI(jt_33, jt_34, jt_35, jt_32)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_waitForImage_2__hOS__xImage_String(l_imageCompleteUtil, l_touchButtonTurnRightResourceImage, jgetf_RESOURCE(l_touchButtonTurnRightResource))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hSU(this, jgetf_RESOURCE(l_touchButtonTurnRightResource), OneRowSpriteIndexedAnimationFactory__s_createFactory_2__hOU(l_touchButtonTurnRightResourceImage, AnimationBehaviorFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hSO__xString_NullAnimationFactory(this, jgetf_HINT(l_touchButtonTurnRightResource), l_nullAnimationFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_37 = l_progressCanvas
    jt_38 = l_portion
    jt_39 = l_loadingString
    jt_36 = l_index
    l_index = l_index + 1
    jm_addPortion_3__hISI(jt_37, jt_38, jt_39, jt_36)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_waitForImage_2__hOS__xImage_String(l_imageCompleteUtil, l_touchButtonStrafeLeftResourceImage, jgetf_RESOURCE(l_touchButtonStrafeLeftResource))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hSU(this, jgetf_RESOURCE(l_touchButtonStrafeLeftResource), OneRowSpriteIndexedAnimationFactory__s_createFactory_2__hOU(l_touchButtonStrafeLeftResourceImage, AnimationBehaviorFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hSO__xString_NullAnimationFactory(this, jgetf_HINT(l_touchButtonStrafeLeftResource), l_nullAnimationFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_41 = l_progressCanvas
    jt_42 = l_portion
    jt_43 = l_loadingString
    jt_40 = l_index
    l_index = l_index + 1
    jm_addPortion_3__hISI(jt_41, jt_42, jt_43, jt_40)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_waitForImage_2__hOS__xImage_String(l_imageCompleteUtil, l_touchButtonStrafeRightResourceImage, jgetf_RESOURCE(l_touchButtonStrafeRightResource))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hSU(this, jgetf_RESOURCE(l_touchButtonStrafeRightResource), OneRowSpriteIndexedAnimationFactory__s_createFactory_2__hOU(l_touchButtonStrafeRightResourceImage, AnimationBehaviorFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hSO__xString_NullAnimationFactory(this, jgetf_HINT(l_touchButtonStrafeRightResource), l_nullAnimationFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isOverScan_0(jm_getOperatingSystemInstance_0(OperatingSystemFactory__s_getInstance_0())) <> 0) Then
        l_touchButtonStartHintResource = jm_getWithKey_1__hS(l_imageCache, jgetf_HINT(TouchButtonStartResource__s_getInstance_0()))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_2__hSU(this, jgetf_HINT(l_touchButtonStartResource), OneRowSpriteIndexedAnimationFactory__s_createFactory_2__hOU(l_touchButtonStartHintResource, AnimationBehaviorFactory__s_getInstance_0()))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_add_2__hSO__xString_NullAnimationFactory(this, jgetf_HINT(l_touchButtonStartResource), l_nullAnimationFactory)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_init_1__hI(this, l_level)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__m_isLoadingLevel_1__pI%(this%, p_level%)
    Local l_level%, l_resourceLoadingLevelFactory%
    l_level = p_level
    l_resourceLoadingLevelFactory = ResourceLoadingLevelFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_level = jm_getLevel_0(jgetf_LOAD_TOUCH(l_resourceLoadingLevelFactory))) Then
        Return 1
    Else
        Return BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_isLoadingLevel_1__hI(this, l_level)
    EndIf
    Return 0
    Return 0
End Function
Function TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__m_isFeature_0%(this%)
    If (jm_isDefault_1__hU(Features__s_getInstance_0(), jgetf_OPENGL(OpenGLFeatureFactory__s_getInstance_0())) = 0) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_44d46de6809af66a "TouchButton Animations"
; jstr jls_c9888cb764abc5c3 " Loading: "

