; jpackage org.allbinary.graphics.opengles
; jclass OpenGLConfiguration extends Object
; jfield OpenGLConfiguration logUtil commonStrings opengl type imageColor color versionSelector
Global OpenGLConfiguration__sinit% = 0
Global OpenGLConfiguration__sv_instance% = 0
Function OpenGLConfiguration__sget_instance%()
    OpenGLConfiguration__clinit()
    Return OpenGLConfiguration__sv_instance
    Return 0
End Function
Function OpenGLConfiguration__sset_instance%(v%)
    OpenGLConfiguration__clinit()
    OpenGLConfiguration__sv_instance = v
    Return v
    Return 0
End Function
Function OpenGLConfiguration__clinit%()
    If (OpenGLConfiguration__sinit <> 0) Then
        Return 0
    EndIf
    OpenGLConfiguration__sinit = 1
    Object__clinit()
    OpenGLConfiguration__sv_instance = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function OpenGLConfiguration__initFields%(this%)
    OpenGLConfiguration__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLConfiguration__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLConfiguration__uset_opengl(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLConfiguration__uset_type(this, jgetf_OPENGL_AS_GAME_THREAD(OpenGLFeatureFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLConfiguration__uset_imageColor(this, jgetf_IMAGE_COLOR_DEPTH_4444(OpenGLFeatureFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLConfiguration__uset_color(this, jgetf_IMAGE_COLOR_DEPTH_4444(OpenGLFeatureFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLConfiguration__uset_versionSelector(this, jgetf_OPENGL_AUTO_SELECT(OpenGLFeatureFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLConfiguration__s_getInstance_0%()
    OpenGLConfiguration__clinit()
    If (OpenGLConfiguration__sget_instance() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        OpenGLConfiguration__sset_instance(OpenGLConfiguration__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return OpenGLConfiguration__sget_instance()
    Return 0
    Return 0
End Function
Function OpenGLConfiguration__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLConfiguration__initFields(this)
    Return 0
    Return 0
End Function
Function OpenGLConfiguration__new_0%()
    Local this%
    OpenGLConfiguration__clinit()
    this = jnew(jcid_OpenGLConfiguration, jsize_OpenGLConfiguration)
    OpenGLConfiguration__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OpenGLConfiguration__m_write_0%(this%)
    Return 0
    Return 0
End Function
Function OpenGLConfiguration__m_init_0%(this%)
    Local l_features%, jt_0%
    l_features = Features__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isChangedFeature_1__hU(ChangedGameFeatureListener__s_getInstance_0(), jgetf_STATIC(MainFeatureFactory__s_getInstance_0())) <> 0) Then
        If (jm_isOpenGL_0(this) <> 0) Then
            If (jm_isDefault_1__hU(l_features, jgetf_OPENGL(OpenGLFeatureFactory__s_getInstance_0())) = 0) Then
                jm_putF_3__hSOS(OpenGLConfiguration__uget_logUtil(this), jr_str(jls_de544e345af7d818), this, jgetf_INIT(OpenGLConfiguration__uget_commonStrings(this)))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_addDefault_1__hU(l_features, jgetf_OPENGL(OpenGLFeatureFactory__s_getInstance_0()))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_putF_3__hSOS(OpenGLConfiguration__uget_logUtil(this), jr_concat(jr_str(jls_9f5bcebe95e57d40), jr_strOf(jm_getType_0(this))), this, jgetf_INIT(OpenGLConfiguration__uget_commonStrings(this)))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_addDefault_1__hO(l_features, jm_getType_0(this))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_putF_3__hSOS(OpenGLConfiguration__uget_logUtil(this), jr_concat(jr_str(jls_d06b0ef48c4873aa), jr_strOf(jm_getImageColor_0(this))), this, jgetf_INIT(OpenGLConfiguration__uget_commonStrings(this)))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_addDefault_1__hO(l_features, jm_getImageColor_0(this))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_putF_3__hSOS(OpenGLConfiguration__uget_logUtil(this), jr_concat(jr_str(jls_1456e3d40bd4c567), jr_strOf(jm_getColor_0(this))), this, jgetf_INIT(OpenGLConfiguration__uget_commonStrings(this)))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_addDefault_1__hO(l_features, jm_getColor_0(this))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_putF_3__hSOS(OpenGLConfiguration__uget_logUtil(this), jr_concat(jr_str(jls_be2e08234e205800), jr_strOf(jm_getVersionSelector_0(this))), this, jgetf_INIT(OpenGLConfiguration__uget_commonStrings(this)))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_addDefault_1__hO(l_features, jm_getVersionSelector_0(this))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        Else
            jm_putF_3__hSOS(OpenGLConfiguration__uget_logUtil(this), jr_str(jls_765d96892ee44d34), this, jgetf_INIT(OpenGLConfiguration__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    Else
        jt_0 = (jm_isOpenGL_0(this) <> 0)
        If jt_0 Then
            jt_0 = (jm_isDefault_1__hU(l_features, jgetf_OPENGL(OpenGLFeatureFactory__s_getInstance_0())) = 0)
        EndIf
        If jt_0 Then
            PreLogUtil__s_put_3__hSOS(jr_str(jls_5dcb5fd3217a1c38), this, jgetf_INIT(OpenGLConfiguration__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    PreLogUtil__s_put_3__hSOS(jm_toString_0(this), this, jgetf_INIT(OpenGLConfiguration__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLConfiguration__m_update_2__pOZ%(this%, p_gameFeature%, p_colorLocked%)
    Local l_gameFeature%, l_colorLocked%, l_features%, l_openGLFeatureFactory%, l_modified%
    Local jt_0%, jt_1%, jt_2%, jt_3%, jt_4%, jt_5%
    l_gameFeature = p_gameFeature
    l_colorLocked = p_colorLocked
    l_features = Features__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_openGLFeatureFactory = OpenGLFeatureFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_modified = 0
    If (l_gameFeature = jgetf_OPENGL(l_openGLFeatureFactory)) Then
        If (jm_isFeature_1__hO(l_features, l_gameFeature) <> 0) Then
            If (jm_isOpenGL_0(this) = 0) Then
                jm_setOpenGL_1__hZ(this, 1)
                If (jexc <> 0) Then
                    Return 0
                EndIf
                l_modified = 1
            EndIf
        Else
            If (jm_isOpenGL_0(this) <> 0) Then
                jm_setOpenGL_1__hZ(this, 0)
                If (jexc <> 0) Then
                    Return 0
                EndIf
                l_modified = 1
            EndIf
        EndIf
    EndIf
    jt_0 = (l_gameFeature = jgetf_OPENGL_AND_GAME_HAVE_DIFFERENT_THREADS(l_openGLFeatureFactory))
    If Not jt_0 Then
        jt_0 = (l_gameFeature = jgetf_OPENGL_AS_GAME_THREAD(l_openGLFeatureFactory))
    EndIf
    If jt_0 Then
        If (jm_isFeature_1__hO(l_features, l_gameFeature) <> 0) Then
            If (l_gameFeature <> jm_getType_0(this)) Then
                jm_setType_1__hO(this, l_gameFeature)
                If (jexc <> 0) Then
                    Return 0
                EndIf
                l_modified = 1
            EndIf
        EndIf
    EndIf
    jt_1 = (l_gameFeature = jgetf_IMAGE_COLOR_DEPTH_4444(l_openGLFeatureFactory))
    If Not jt_1 Then
        jt_1 = (l_gameFeature = jgetf_IMAGE_COLOR_DEPTH_565(l_openGLFeatureFactory))
    EndIf
    jt_2 = jt_1
    If Not jt_2 Then
        jt_2 = (l_gameFeature = jgetf_IMAGE_COLOR_DEPTH_8888(l_openGLFeatureFactory))
    EndIf
    If jt_2 Then
        If (jm_isFeature_1__hO(l_features, l_gameFeature) <> 0) Then
            If (jm_getImageColor_0(this) <> l_gameFeature) Then
                jm_setImageColor_1__hO(this, l_gameFeature)
                If (jexc <> 0) Then
                    Return 0
                EndIf
                If (l_colorLocked <> 0) Then
                    If (l_gameFeature = jgetf_IMAGE_COLOR_DEPTH_4444(l_openGLFeatureFactory)) Then
                        jm_setColor_1__hU(this, jgetf_OPENGL_COLOR_DEPTH_4444(l_openGLFeatureFactory))
                        If (jexc <> 0) Then
                            Return 0
                        EndIf
                    ElseIf (l_gameFeature = jgetf_IMAGE_COLOR_DEPTH_565(l_openGLFeatureFactory)) Then
                        jm_setColor_1__hU(this, jgetf_OPENGL_COLOR_DEPTH_565(l_openGLFeatureFactory))
                        If (jexc <> 0) Then
                            Return 0
                        EndIf
                    ElseIf (l_gameFeature = jgetf_IMAGE_COLOR_DEPTH_8888(l_openGLFeatureFactory)) Then
                        jm_setColor_1__hU(this, jgetf_OPENGL_COLOR_DEPTH_8888(l_openGLFeatureFactory))
                        If (jexc <> 0) Then
                            Return 0
                        EndIf
                    EndIf
                EndIf
                l_modified = 1
            EndIf
        EndIf
    EndIf
    jt_3 = (l_gameFeature = jgetf_OPENGL_COLOR_DEPTH_4444(l_openGLFeatureFactory))
    If Not jt_3 Then
        jt_3 = (l_gameFeature = jgetf_OPENGL_COLOR_DEPTH_565(l_openGLFeatureFactory))
    EndIf
    jt_4 = jt_3
    If Not jt_4 Then
        jt_4 = (l_gameFeature = jgetf_OPENGL_COLOR_DEPTH_8888(l_openGLFeatureFactory))
    EndIf
    If jt_4 Then
        If (jm_isFeature_1__hO(l_features, l_gameFeature) <> 0) Then
            If (jm_getColor_0(this) <> l_gameFeature) Then
                jm_setColor_1__hO(this, l_gameFeature)
                If (jexc <> 0) Then
                    Return 0
                EndIf
                l_modified = 1
            EndIf
        EndIf
    EndIf
    jt_5 = (l_gameFeature = jgetf_OPENGL_AUTO_SELECT(l_openGLFeatureFactory))
    If Not jt_5 Then
        jt_5 = (l_gameFeature = jgetf_OPENGL_MINIMUM(l_openGLFeatureFactory))
    EndIf
    If jt_5 Then
        If (jm_isFeature_1__hO(l_features, l_gameFeature) <> 0) Then
            jm_setVersionSelector_1__hO(this, l_gameFeature)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        l_modified = 1
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLConfiguration__m_setOpenGL_1__pZ%(this%, p_opengl%)
    Local l_opengl%
    l_opengl = p_opengl
    OpenGLConfiguration__uset_opengl(this, l_opengl)
    Return 0
    Return 0
End Function
Function OpenGLConfiguration__m_isOpenGL_0%(this%)
    Return OpenGLConfiguration__uget_opengl(this)
    Return 0
    Return 0
End Function
Function OpenGLConfiguration__m_setImageColor_1__pO%(this%, p_imageColor%)
    Local l_imageColor%
    l_imageColor = p_imageColor
    OpenGLConfiguration__uset_imageColor(this, l_imageColor)
    Return 0
    Return 0
End Function
Function OpenGLConfiguration__m_getImageColor_0%(this%)
    Return OpenGLConfiguration__uget_imageColor(this)
    Return 0
    Return 0
End Function
Function OpenGLConfiguration__m_setColor_1__pO%(this%, p_color%)
    Local l_color%
    l_color = p_color
    OpenGLConfiguration__uset_color(this, l_color)
    Return 0
    Return 0
End Function
Function OpenGLConfiguration__m_getColor_0%(this%)
    Return OpenGLConfiguration__uget_color(this)
    Return 0
    Return 0
End Function
Function OpenGLConfiguration__m_setVersionSelector_1__pO%(this%, p_versionSelector%)
    Local l_versionSelector%
    l_versionSelector = p_versionSelector
    OpenGLConfiguration__uset_versionSelector(this, l_versionSelector)
    Return 0
    Return 0
End Function
Function OpenGLConfiguration__m_getVersionSelector_0%(this%)
    Return OpenGLConfiguration__uget_versionSelector(this)
    Return 0
    Return 0
End Function
Function OpenGLConfiguration__m_setType_1__pO%(this%, p_type%)
    Local l_type%
    l_type = p_type
    OpenGLConfiguration__uset_type(this, l_type)
    Return 0
    Return 0
End Function
Function OpenGLConfiguration__m_getType_0%(this%)
    Return OpenGLConfiguration__uget_type(this)
    Return 0
    Return 0
End Function
Function OpenGLConfiguration__m_toString_0%(this%)
    Local l_stringBuffer%, l_stringUtil%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringUtil = StringUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_08346b558858988d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendboolean_1__hZ(l_stringBuffer, jm_isOpenGL_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_d56039e6fced9305))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_1__hO(l_stringUtil, jm_getVersionSelector_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_88e2548255c473af))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_1__hO(l_stringUtil, jm_getType_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_890f84913b5d5f4d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_1__hO(l_stringUtil, jm_getImageColor_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_1cb2cfbbbf6292a5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_1__hO(l_stringUtil, jm_getColor_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_08346b558858988d " isOpenGL: "
; jstr jls_1456e3d40bd4c567 "Using OpenGL Color Feature: "
; jstr jls_1cb2cfbbbf6292a5 " Color: "
; jstr jls_5dcb5fd3217a1c38 "OpenGL is set but not Enabled since Statics where not cleared (Reboot or Complete exit is Required)"
; jstr jls_765d96892ee44d34 "OpenGL is Off"
; jstr jls_88e2548255c473af " Type: "
; jstr jls_890f84913b5d5f4d " Image Color: "
; jstr jls_9f5bcebe95e57d40 "Using OpenGL Type Feature: "
; jstr jls_be2e08234e205800 "Using OpenGL Version Selector Feature: "
; jstr jls_d06b0ef48c4873aa "Using OpenGL ImageColor Feature: "
; jstr jls_d56039e6fced9305 " VersionSelector: "
; jstr jls_de544e345af7d818 "Turning on OpenGL"

