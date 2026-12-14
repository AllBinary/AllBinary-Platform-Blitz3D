; jpackage org.allbinary.configuration
; jclass ApplicationConfiguration extends Object
; jfield ApplicationConfiguration logUtil fullscreen showTitleBar progressBarView FILE
Global ApplicationConfiguration__sinit% = 0
Global ApplicationConfiguration__sv_instance% = 0
Function ApplicationConfiguration__sget_instance%()
    ApplicationConfiguration__clinit()
    Return ApplicationConfiguration__sv_instance
    Return 0
End Function
Function ApplicationConfiguration__sset_instance%(v%)
    ApplicationConfiguration__clinit()
    ApplicationConfiguration__sv_instance = v
    Return v
    Return 0
End Function
Function ApplicationConfiguration__clinit%()
    If (ApplicationConfiguration__sinit <> 0) Then
        Return 0
    EndIf
    ApplicationConfiguration__sinit = 1
    Object__clinit()
    ApplicationConfiguration__sv_instance = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function ApplicationConfiguration__initFields%(this%)
    ApplicationConfiguration__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ApplicationConfiguration__uset_fullscreen(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ApplicationConfiguration__uset_showTitleBar(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ApplicationConfiguration__uset_progressBarView(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ApplicationConfiguration__uset_FILE(this, jr_str(jls_762952bb420da910))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ApplicationConfiguration__s_getInstance_0%()
    ApplicationConfiguration__clinit()
    If (ApplicationConfiguration__sget_instance() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        ApplicationConfiguration__sset_instance(ApplicationConfiguration__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return ApplicationConfiguration__sget_instance()
    Return 0
    Return 0
End Function
Function ApplicationConfiguration__init_0%(this%)
    Local jt_0%, l_e%, l_commonStrings%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ApplicationConfiguration__initFields(this)
    Repeat
        If (jm_isFile_1__hS(FileFactory__s_getInstance_0(), ApplicationConfiguration__uget_FILE(this)) <> 0) Then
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
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSU(ApplicationConfiguration__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_CONSTRUCTOR(l_commonStrings), l_e)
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
Function ApplicationConfiguration__new_0%()
    Local this%
    ApplicationConfiguration__clinit()
    this = jnew(jcid_ApplicationConfiguration, jsize_ApplicationConfiguration)
    ApplicationConfiguration__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ApplicationConfiguration__m_read_0%(this%)
    Local l_fileInputStreamFactory%, l_fileInputStream%, l_dataInputStream%, l_fullScreen%, l_progressBarView%
    Local l_showTitleBar%
    l_fileInputStreamFactory = FileStreamFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_fileInputStream = jm_getFileInputStreamInstance_2__hSS(l_fileInputStreamFactory, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), ApplicationConfiguration__uget_FILE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_dataInputStream = AbDataInputStream__new_1(l_fileInputStream)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_fullScreen = jm_readInt_0(l_dataInputStream)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_fullScreen = 0) Then
        jm_setFullscreen_1__hZ(this, 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (l_fullScreen = 1) Then
        jm_setFullscreen_1__hZ(this, 1)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jthrow(Exception__new_1(jr_str(jls_d9d56b5ac6f7aaa2)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_progressBarView = jm_readInt_0(l_dataInputStream)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_progressBarView = 0) Then
        jm_setProgressBarView_1__hZ(this, 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (l_progressBarView = 1) Then
        jm_setProgressBarView_1__hZ(this, 1)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jthrow(Exception__new_1(jr_str(jls_87f3021de32a3576)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_showTitleBar = jm_readInt_0(l_dataInputStream)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_showTitleBar = 0) Then
        jm_setShowTitleBar_1__hZ(this, 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (l_showTitleBar = 1) Then
        jm_setShowTitleBar_1__hZ(this, 1)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jthrow(Exception__new_1(jr_str(jls_bd6220ef9b749a69)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_putF_3__hSOS(ApplicationConfiguration__uget_logUtil(this), jr_concat(jr_str(jls_85611aa86b725401), jm_toString_0(this)), this, jr_str(jls_ecae13117d6f0584))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ApplicationConfiguration__m_write_0%(this%)
    Local l_closeable%, l_fileInputStreamFactory%, l_fileOutputStream%, l_dataOutputStream%
    Local jt_0%, l_e%, jsave_N73196%
    l_closeable = NullCloseable__sget_NULL_CLOSEABLE()
    Repeat
        jm_putF_3__hSOS(ApplicationConfiguration__uget_logUtil(this), jr_concat(jr_str(jls_eb34348b7bac344a), jm_toString_0(this)), this, jr_str(jls_efb2a684e4afb7d5))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_fileInputStreamFactory = FileStreamFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_fileOutputStream = jm_getFileOutputStreamInstance_2__hSS(l_fileInputStreamFactory, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), ApplicationConfiguration__uget_FILE(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_dataOutputStream = AbDataOutputStream__new_1(l_fileOutputStream)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_closeable = l_dataOutputStream
        If (jm_isFullscreen_0(this) <> 0) Then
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
        If (jm_isProgressBarView_0(this) <> 0) Then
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
        If (jm_isShowTitleBar_0(this) <> 0) Then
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
    jsave_N73196 = jexc
    jexc = 0
    jm_close_1__hO__xCloseable(StreamUtil__s_getInstance_0(), l_closeable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jexc = 0) Then
        jexc = jsave_N73196
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ApplicationConfiguration__m_update_1__pO%(this%, p_gameFeature%)
    Local l_gameFeature%, l_features%
    l_gameFeature = p_gameFeature
    If (l_gameFeature = jgetf_FULL_SCREEN(MainFeatureFactory__s_getInstance_0())) Then
        l_features = Features__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_isFeature_1__hO__xFeature(l_features, l_gameFeature) <> 0) Then
            If (jm_isFullscreen_0(this) = 0) Then
                jm_setFullscreen_1__hZ(this, 1)
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_write_0(this)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        Else
            If (jm_isFullscreen_0(this) <> 0) Then
                jm_setFullscreen_1__hZ(this, 0)
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_write_0(this)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function ApplicationConfiguration__m_setFullscreen_1__pZ%(this%, p_fullscreen%)
    Local l_fullscreen%
    l_fullscreen = p_fullscreen
    ApplicationConfiguration__uset_fullscreen(this, l_fullscreen)
    Return 0
    Return 0
End Function
Function ApplicationConfiguration__m_isFullscreen_0%(this%)
    Return ApplicationConfiguration__uget_fullscreen(this)
    Return 0
    Return 0
End Function
Function ApplicationConfiguration__m_setShowTitleBar_1__pZ%(this%, p_showTitleBar%)
    Local l_showTitleBar%
    l_showTitleBar = p_showTitleBar
    ApplicationConfiguration__uset_showTitleBar(this, l_showTitleBar)
    Return 0
    Return 0
End Function
Function ApplicationConfiguration__m_isShowTitleBar_0%(this%)
    Return ApplicationConfiguration__uget_showTitleBar(this)
    Return 0
    Return 0
End Function
Function ApplicationConfiguration__m_setProgressBarView_1__pZ%(this%, p_progressBarView%)
    Local l_progressBarView%
    l_progressBarView = p_progressBarView
    ApplicationConfiguration__uset_progressBarView(this, l_progressBarView)
    Return 0
    Return 0
End Function
Function ApplicationConfiguration__m_isProgressBarView_0%(this%)
    Return ApplicationConfiguration__uget_progressBarView(this)
    Return 0
    Return 0
End Function
Function ApplicationConfiguration__m_toString_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_ae926fa4ed4d57c8))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendboolean_1__hZ(l_stringBuffer, jm_isFullscreen_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_20e68cd19a96c39c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendboolean_1__hZ(l_stringBuffer, jm_isProgressBarView_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_05438d17909040c8))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendboolean_1__hZ(l_stringBuffer, jm_isShowTitleBar_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_05438d17909040c8 " isShowTitleBar: "
; jstr jls_20e68cd19a96c39c " isProgressBarView: "
; jstr jls_762952bb420da910 "ReloadConfiguration.dat"
; jstr jls_85611aa86b725401 "Read Configuration: "
; jstr jls_87f3021de32a3576 "Invalid ProgressBarView ActivityConfiguration"
; jstr jls_ae926fa4ed4d57c8 "isFullscreen: "
; jstr jls_bd6220ef9b749a69 "Invalid ShowTitleBar ActivityConfiguration"
; jstr jls_d9d56b5ac6f7aaa2 "Invalid FullScreen ActivityConfiguration"
; jstr jls_eb34348b7bac344a "Write Configuration: "
; jstr jls_ecae13117d6f0584 "read"
; jstr jls_efb2a684e4afb7d5 "write"

