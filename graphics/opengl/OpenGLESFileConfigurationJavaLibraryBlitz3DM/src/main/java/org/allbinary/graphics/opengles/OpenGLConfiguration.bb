; jpackage org.allbinary.graphics.opengles
; jclass OpenGLConfiguration extends Object
; jfield OpenGLConfiguration logUtil FILE commonStrings tsUtil opengl type imageColor color versionSelector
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
    OpenGLConfiguration__uset_FILE(this, jr_str(jls_0a73d3f31fb81ba3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLConfiguration__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLConfiguration__uset_tsUtil(this, TsUtil__s_getInstance_0())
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
    Local jt_0%, l_e%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLConfiguration__initFields(this)
    Repeat
        If (jm_isFile_1__hS(FileFactory__s_getInstance_0(), OpenGLConfiguration__uget_FILE(this)) <> 0) Then
            jm_read_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jm_write_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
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
        jm_put_4__hSOSU(OpenGLConfiguration__uget_logUtil(this), jgetf_EXCEPTION(OpenGLConfiguration__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(OpenGLConfiguration__uget_commonStrings(this)), l_e)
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
Function OpenGLConfiguration__m_read_0%(this%)
    Local l_openGLFeatureFactory%, l_fileInputStreamFactory%, l_fileInputStream%, l_dataInputStream%
    Local l_openGLValue%, l_version%, l_type%, l_imageColor%, l_color%
    l_openGLFeatureFactory = OpenGLFeatureFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_fileInputStreamFactory = FileStreamFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_fileInputStream = jm_getFileInputStreamInstance_2__hSS(l_fileInputStreamFactory, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), OpenGLConfiguration__uget_FILE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_dataInputStream = DataInputStream__new_1(l_fileInputStream)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_openGLValue = jm_readInt_0(l_dataInputStream)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_openGLValue = 0) Then
        jm_setOpenGL_1__hZ(this, 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (l_openGLValue = 1) Then
        jm_setOpenGL_1__hZ(this, 1)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jthrow(Exception__new_1(jr_str(jls_9266a997ddc3d003)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_version = jm_readUTF_0(l_dataInputStream)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_compareTo_2__hSS(OpenGLConfiguration__uget_tsUtil(this), l_version, jm_getName_0(jgetf_OPENGL_AUTO_SELECT(l_openGLFeatureFactory))) = 0) Then
        jm_setVersionSelector_1__hU(this, jgetf_OPENGL_AUTO_SELECT(l_openGLFeatureFactory))
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (jm_compareTo_2__hSS(OpenGLConfiguration__uget_tsUtil(this), l_version, jm_getName_0(jgetf_OPENGL_MINIMUM(l_openGLFeatureFactory))) = 0) Then
        jm_setVersionSelector_1__hU(this, jgetf_OPENGL_MINIMUM(l_openGLFeatureFactory))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jthrow(Exception__new_1(jr_concat(jr_str(jls_d29f105fe49fd998), l_version)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_type = jm_readUTF_0(l_dataInputStream)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_compareTo_2__hSS(OpenGLConfiguration__uget_tsUtil(this), l_type, jm_getName_0(jgetf_OPENGL_AS_GAME_THREAD(l_openGLFeatureFactory))) = 0) Then
        jm_setType_1__hU(this, jgetf_OPENGL_AS_GAME_THREAD(l_openGLFeatureFactory))
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (jm_compareTo_2__hSS(OpenGLConfiguration__uget_tsUtil(this), l_type, jm_getName_0(jgetf_OPENGL_AND_GAME_HAVE_DIFFERENT_THREADS(l_openGLFeatureFactory))) = 0) Then
        jm_setType_1__hU(this, jgetf_OPENGL_AND_GAME_HAVE_DIFFERENT_THREADS(l_openGLFeatureFactory))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jthrow(Exception__new_1(jr_str(jls_0a93c19f9dfe1688)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_imageColor = jm_readUTF_0(l_dataInputStream)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_compareTo_2__hSS(OpenGLConfiguration__uget_tsUtil(this), l_imageColor, jm_getName_0(jgetf_IMAGE_COLOR_DEPTH_4444(l_openGLFeatureFactory))) = 0) Then
        jm_setImageColor_1__hU(this, jgetf_IMAGE_COLOR_DEPTH_4444(l_openGLFeatureFactory))
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (jm_compareTo_2__hSS(OpenGLConfiguration__uget_tsUtil(this), l_imageColor, jm_getName_0(jgetf_IMAGE_COLOR_DEPTH_4444(l_openGLFeatureFactory))) = 0) Then
        jm_setImageColor_1__hU(this, jgetf_IMAGE_COLOR_DEPTH_4444(l_openGLFeatureFactory))
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (jm_compareTo_2__hSS(OpenGLConfiguration__uget_tsUtil(this), l_imageColor, jm_getName_0(jgetf_IMAGE_COLOR_DEPTH_4444(l_openGLFeatureFactory))) = 0) Then
        jm_setImageColor_1__hU(this, jgetf_IMAGE_COLOR_DEPTH_4444(l_openGLFeatureFactory))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jthrow(Exception__new_1(jr_concat(jr_str(jls_c8de6440781d6ce6), l_imageColor)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_color = jm_readUTF_0(l_dataInputStream)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_compareTo_2__hSS(OpenGLConfiguration__uget_tsUtil(this), l_color, jm_getName_0(jgetf_OPENGL_COLOR_DEPTH_4444(l_openGLFeatureFactory))) = 0) Then
        jm_setColor_1__hU(this, jgetf_OPENGL_COLOR_DEPTH_4444(l_openGLFeatureFactory))
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (jm_compareTo_2__hSS(OpenGLConfiguration__uget_tsUtil(this), l_color, jm_getName_0(jgetf_OPENGL_COLOR_DEPTH_565(l_openGLFeatureFactory))) = 0) Then
        jm_setColor_1__hU(this, jgetf_OPENGL_COLOR_DEPTH_565(l_openGLFeatureFactory))
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (jm_compareTo_2__hSS(OpenGLConfiguration__uget_tsUtil(this), l_color, jm_getName_0(jgetf_OPENGL_COLOR_DEPTH_8888(l_openGLFeatureFactory))) = 0) Then
        jm_setColor_1__hU(this, jgetf_OPENGL_COLOR_DEPTH_8888(l_openGLFeatureFactory))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jthrow(Exception__new_1(jr_concat(jr_str(jls_375d289b80059cf0), l_color)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    PreLogUtil__s_put_3__hSOS(jr_concat(jr_str(jls_85611aa86b725401), jm_toString_0(this)), this, jr_str(jls_ecae13117d6f0584))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLConfiguration__m_write_0%(this%)
    Local l_closeable%, l_fileInputStreamFactory%, l_fileOutputStream%, l_dataOutputStream%
    Local jt_0%, l_e%, jsave_N75197%
    l_closeable = NullCloseable__sget_NULL_CLOSEABLE()
    Repeat
        PreLogUtil__s_put_3__hSOS(jr_concat(jr_str(jls_eb34348b7bac344a), jm_toString_0(this)), this, jr_str(jls_efb2a684e4afb7d5))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_fileInputStreamFactory = FileStreamFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_fileOutputStream = jm_getFileOutputStreamInstance_2__hSS(l_fileInputStreamFactory, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), OpenGLConfiguration__uget_FILE(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_dataOutputStream = AbDataOutputStream__new_1(l_fileOutputStream)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_closeable = l_dataOutputStream
        If (jm_isOpenGL_0(this) <> 0) Then
            jm_writeInt_1__hI(l_dataOutputStream, 1)
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jm_writeInt_1__hI(l_dataOutputStream, 0)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_writeUTF_1__hS(l_dataOutputStream, jm_getName_0(jm_getVersionSelector_0(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_writeUTF_1__hS(l_dataOutputStream, jm_getName_0(jm_getType_0(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_writeUTF_1__hS(l_dataOutputStream, jm_getName_0(jm_getImageColor_0(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_writeUTF_1__hS(l_dataOutputStream, jm_getName_0(jm_getColor_0(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_flush_0(l_dataOutputStream)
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
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jsave_N75197 = jexc
    jexc = 0
    jm_close_1__hO__xCloseable(StreamUtil__s_getInstance_0(), l_closeable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jexc = 0) Then
        jexc = jsave_N75197
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLConfiguration__m_init_0%(this%)
    Local l_features%, l_openGLFeatureFactory%, jt_0%, jt_1%, jt_2%
    l_features = Features__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isChangedFeature_1__hU(ChangedGameFeatureListener__s_getInstance_0(), jgetf_STATIC(MainFeatureFactory__s_getInstance_0())) <> 0) Then
        l_openGLFeatureFactory = OpenGLFeatureFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_isOpenGL_0(this) <> 0) Then
            jt_0 = (jm_isFeature_1__hU(l_features, jgetf_OPENGL_2D(l_openGLFeatureFactory)) <> 0)
            If Not jt_0 Then
                jt_0 = (jm_isFeature_1__hU(l_features, jgetf_OPENGL_3D(l_openGLFeatureFactory)) <> 0)
            EndIf
            jt_1 = jt_0
            If Not jt_1 Then
                jt_1 = (jm_isFeature_1__hU(l_features, jgetf_OPENGL_2D_AND_3D(l_openGLFeatureFactory)) <> 0)
            EndIf
            If jt_1 Then
                If (jm_isDefault_1__hU(l_features, jgetf_OPENGL(OpenGLFeatureFactory__s_getInstance_0())) = 0) Then
                    jm_putF_3__hSOS(OpenGLConfiguration__uget_logUtil(this), jr_str(jls_257670820c794748), this, jgetf_INIT(OpenGLConfiguration__uget_commonStrings(this)))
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
                jm_putF_3__hSOS(OpenGLConfiguration__uget_logUtil(this), jr_str(jls_adcd9653792575aa), this, jgetf_INIT(OpenGLConfiguration__uget_commonStrings(this)))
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
        jt_2 = (jm_isOpenGL_0(this) <> 0)
        If jt_2 Then
            jt_2 = (jm_isDefault_1__hU(l_features, jgetf_OPENGL(OpenGLFeatureFactory__s_getInstance_0())) = 0)
        EndIf
        If jt_2 Then
            PreLogUtil__s_put_3__hSOS(jr_str(jls_ca0112200c6feaae), this, jgetf_INIT(OpenGLConfiguration__uget_commonStrings(this)))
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
        If (jm_isFeature_1__hO__xFeature(l_features, l_gameFeature) <> 0) Then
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
        If (jm_isFeature_1__hO__xFeature(l_features, l_gameFeature) <> 0) Then
            If (l_gameFeature <> jm_getType_0(this)) Then
                jm_setType_1__hO__xOpenGLFeature(this, l_gameFeature)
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
        If (jm_isFeature_1__hO__xFeature(l_features, l_gameFeature) <> 0) Then
            If (jm_getImageColor_0(this) <> l_gameFeature) Then
                jm_setImageColor_1__hO__xOpenGLFeature(this, l_gameFeature)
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
        If (jm_isFeature_1__hO__xFeature(l_features, l_gameFeature) <> 0) Then
            If (jm_getColor_0(this) <> l_gameFeature) Then
                jm_setColor_1__hO__xOpenGLFeature(this, l_gameFeature)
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
        If (jm_isFeature_1__hO__xFeature(l_features, l_gameFeature) <> 0) Then
            jm_setVersionSelector_1__hO__xOpenGLFeature(this, l_gameFeature)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        l_modified = 1
    EndIf
    If (l_modified <> 0) Then
        jm_write_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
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
; jstr jls_0a73d3f31fb81ba3 "OpenGLConfiguration.dat"
; jstr jls_0a93c19f9dfe1688 "OpenGLConfiguration: Error reading image color"
; jstr jls_1456e3d40bd4c567 "Using OpenGL Color Feature: "
; jstr jls_1cb2cfbbbf6292a5 " Color: "
; jstr jls_257670820c794748 "Turning on OpenGL as Default"
; jstr jls_375d289b80059cf0 "OpenGLConfiguration: Error reading color: "
; jstr jls_765d96892ee44d34 "OpenGL is Off"
; jstr jls_85611aa86b725401 "Read Configuration: "
; jstr jls_88e2548255c473af " Type: "
; jstr jls_890f84913b5d5f4d " Image Color: "
; jstr jls_9266a997ddc3d003 "Invalid OpenGL Setting"
; jstr jls_9f5bcebe95e57d40 "Using OpenGL Type Feature: "
; jstr jls_adcd9653792575aa "OpenGL is enabled, but this game does not support OpenGL (Probably from installing with the same package name from a game that had OpenGL available)"
; jstr jls_be2e08234e205800 "Using OpenGL Version Selector Feature: "
; jstr jls_c8de6440781d6ce6 "OpenGLConfiguration: Error reading image color: "
; jstr jls_ca0112200c6feaae "OpenGL is set but not Enabled since statics where not cleared (Reboot or Complete exit is Required)"
; jstr jls_d06b0ef48c4873aa "Using OpenGL ImageColor Feature: "
; jstr jls_d29f105fe49fd998 "OpenGLConfiguration: Error reading version selector: "
; jstr jls_d56039e6fced9305 " VersionSelector: "
; jstr jls_eb34348b7bac344a "Write Configuration: "
; jstr jls_ecae13117d6f0584 "read"
; jstr jls_efb2a684e4afb7d5 "write"

