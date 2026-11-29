; jpackage org.allbinary.media.audio
; jclass AndroidMediaPlayerWrapperListener extends Object
; jfield AndroidMediaPlayerWrapperListener logUtil commonStrings androidMediaPlayerWrapper mOnBufferingUpdateListener mOnPreparedListener mOnErrorListener mOnCompletionListener
Global AndroidMediaPlayerWrapperListener__sinit% = 0
Function AndroidMediaPlayerWrapperListener__clinit%()
    If (AndroidMediaPlayerWrapperListener__sinit <> 0) Then
        Return 0
    EndIf
    AndroidMediaPlayerWrapperListener__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function AndroidMediaPlayerWrapperListener__initFields%(this%)
    AndroidMediaPlayerWrapperListener__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidMediaPlayerWrapperListener__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidMediaPlayerWrapperListener__uset_androidMediaPlayerWrapper(this, AndroidMediaPlayerWrapper__sget_NULL_ANDROID_MEDIA_PLAYER_WRAPPER())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidMediaPlayerWrapperListener__uset_mOnBufferingUpdateListener(this, AndroidMediaPlayerOnBufferingUpdateListener__new_2(this, this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidMediaPlayerWrapperListener__uset_mOnPreparedListener(this, AndroidMediaPlayerOnPreparedListener__new_2(this, this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidMediaPlayerWrapperListener__uset_mOnErrorListener(this, AndroidMediaPlayerOnErrorListener__new_2(this, this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidMediaPlayerWrapperListener__uset_mOnCompletionListener(this, AndroidMediaPlayerOnCompletionListener__new_2(this, this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AndroidMediaPlayerWrapperListener__init_1%(this%, p_androidMediaPlayerWrapper%)
    Local l_androidMediaPlayerWrapper%, l_mediaPlayer%, jt_0%, l_e%
    l_androidMediaPlayerWrapper = p_androidMediaPlayerWrapper
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidMediaPlayerWrapperListener__initFields(this)
    Repeat
        jm_putF_3__hSOS(AndroidMediaPlayerWrapperListener__uget_logUtil(this), jgetf_START(AndroidMediaPlayerWrapperListener__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(AndroidMediaPlayerWrapperListener__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        AndroidMediaPlayerWrapperListener__uset_androidMediaPlayerWrapper(this, l_androidMediaPlayerWrapper)
        l_mediaPlayer = jm_getMediaPlayer_0(l_androidMediaPlayerWrapper)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setOnCompletionListener_1__hO(l_mediaPlayer, AndroidMediaPlayerWrapperListener__uget_mOnCompletionListener(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setOnBufferingUpdateListener_1__hO(l_mediaPlayer, AndroidMediaPlayerWrapperListener__uget_mOnBufferingUpdateListener(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setOnPreparedListener_1__hO(l_mediaPlayer, AndroidMediaPlayerWrapperListener__uget_mOnPreparedListener(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setOnErrorListener_1__hO(l_mediaPlayer, AndroidMediaPlayerWrapperListener__uget_mOnErrorListener(this))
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
        jm_put_4__hSOSU(AndroidMediaPlayerWrapperListener__uget_logUtil(this), jgetf_EXCEPTION(AndroidMediaPlayerWrapperListener__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(AndroidMediaPlayerWrapperListener__uget_commonStrings(this)), l_e)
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
Function AndroidMediaPlayerWrapperListener__new_1%(p_androidMediaPlayerWrapper%)
    Local this%
    AndroidMediaPlayerWrapperListener__clinit()
    this = jnew(jcid_AndroidMediaPlayerWrapperListener, jsize_AndroidMediaPlayerWrapperListener)
    AndroidMediaPlayerWrapperListener__init_1(this, p_androidMediaPlayerWrapper)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jclass MediaPlayerOnBufferingUpdateListener extends Object implements OnBufferingUpdateListener
; jfield MediaPlayerOnBufferingUpdateListener jouter
; jouter MediaPlayerOnBufferingUpdateListener AndroidMediaPlayerWrapperListener
Global MediaPlayerOnBufferingUpdateListener__sinit% = 0
Function MediaPlayerOnBufferingUpdateListener__clinit%()
    If (MediaPlayerOnBufferingUpdateListener__sinit <> 0) Then
        Return 0
    EndIf
    MediaPlayerOnBufferingUpdateListener__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function MediaPlayerOnBufferingUpdateListener__initFields%(this%)
    Return 0
    Return 0
End Function
Function MediaPlayerOnBufferingUpdateListener__init_1%(this%, p_jouter%)
    MediaPlayerOnBufferingUpdateListener__uset_jouter(this, p_jouter)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return MediaPlayerOnBufferingUpdateListener__initFields(this)
    Return 0
End Function
Function MediaPlayerOnBufferingUpdateListener__new_1%(p_jouter%)
    Local this%
    MediaPlayerOnBufferingUpdateListener__clinit()
    this = jnew(jcid_MediaPlayerOnBufferingUpdateListener, jsize_MediaPlayerOnBufferingUpdateListener)
    MediaPlayerOnBufferingUpdateListener__init_1(this, p_jouter)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AndroidMediaPlayerWrapperListener__m_onBufferingUpdate_2__pOI%(this%, p_mediaPlayer%, p_i%)
    Local l_mediaPlayer%, l_i%
    l_mediaPlayer = p_mediaPlayer
    l_i = p_i
    Return 0
    Return 0
End Function
; jclass MediaPlayerOnPreparedListener extends Object implements OnPreparedListener
; jfield MediaPlayerOnPreparedListener jouter
; jouter MediaPlayerOnPreparedListener AndroidMediaPlayerWrapperListener
Global MediaPlayerOnPreparedListener__sinit% = 0
Function MediaPlayerOnPreparedListener__clinit%()
    If (MediaPlayerOnPreparedListener__sinit <> 0) Then
        Return 0
    EndIf
    MediaPlayerOnPreparedListener__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function MediaPlayerOnPreparedListener__initFields%(this%)
    Return 0
    Return 0
End Function
Function MediaPlayerOnPreparedListener__init_1%(this%, p_jouter%)
    MediaPlayerOnPreparedListener__uset_jouter(this, p_jouter)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return MediaPlayerOnPreparedListener__initFields(this)
    Return 0
End Function
Function MediaPlayerOnPreparedListener__new_1%(p_jouter%)
    Local this%
    MediaPlayerOnPreparedListener__clinit()
    this = jnew(jcid_MediaPlayerOnPreparedListener, jsize_MediaPlayerOnPreparedListener)
    MediaPlayerOnPreparedListener__init_1(this, p_jouter)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AndroidMediaPlayerWrapperListener__m_onPrepared_1__pO%(this%, p_mp%)
    Local l_mp%
    l_mp = p_mp
    Return 0
    Return 0
End Function
; jclass MediaPlayerOnErrorListener extends Object implements OnErrorListener
; jfield MediaPlayerOnErrorListener jouter
; jouter MediaPlayerOnErrorListener AndroidMediaPlayerWrapperListener
Global MediaPlayerOnErrorListener__sinit% = 0
Function MediaPlayerOnErrorListener__clinit%()
    If (MediaPlayerOnErrorListener__sinit <> 0) Then
        Return 0
    EndIf
    MediaPlayerOnErrorListener__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function MediaPlayerOnErrorListener__initFields%(this%)
    Return 0
    Return 0
End Function
Function MediaPlayerOnErrorListener__init_1%(this%, p_jouter%)
    MediaPlayerOnErrorListener__uset_jouter(this, p_jouter)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return MediaPlayerOnErrorListener__initFields(this)
    Return 0
End Function
Function MediaPlayerOnErrorListener__new_1%(p_jouter%)
    Local this%
    MediaPlayerOnErrorListener__clinit()
    this = jnew(jcid_MediaPlayerOnErrorListener, jsize_MediaPlayerOnErrorListener)
    MediaPlayerOnErrorListener__init_1(this, p_jouter)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AndroidMediaPlayerWrapperListener__m_onError_3__pOII%(this%, p_mp%, p_what%, p_extra%)
    Local l_mp%, l_what%, l_extra%
    l_mp = p_mp
    l_what = p_what
    l_extra = p_extra
    Return 0
    Return 0
    Return 0
End Function
; jclass MediaPlayerOnCompletionListener extends Object implements OnCompletionListener
; jfield MediaPlayerOnCompletionListener jouter
; jouter MediaPlayerOnCompletionListener AndroidMediaPlayerWrapperListener
Global MediaPlayerOnCompletionListener__sinit% = 0
Function MediaPlayerOnCompletionListener__clinit%()
    If (MediaPlayerOnCompletionListener__sinit <> 0) Then
        Return 0
    EndIf
    MediaPlayerOnCompletionListener__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function MediaPlayerOnCompletionListener__initFields%(this%)
    Return 0
    Return 0
End Function
Function MediaPlayerOnCompletionListener__init_1%(this%, p_jouter%)
    MediaPlayerOnCompletionListener__uset_jouter(this, p_jouter)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return MediaPlayerOnCompletionListener__initFields(this)
    Return 0
End Function
Function MediaPlayerOnCompletionListener__new_1%(p_jouter%)
    Local this%
    MediaPlayerOnCompletionListener__clinit()
    this = jnew(jcid_MediaPlayerOnCompletionListener, jsize_MediaPlayerOnCompletionListener)
    MediaPlayerOnCompletionListener__init_1(this, p_jouter)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AndroidMediaPlayerWrapperListener__m_onCompletion_1__pO%(this%, p_mp%)
    Local l_mp%
    l_mp = p_mp
    Return 0
    Return 0
End Function
; jclass AndroidMediaPlayerOnBufferingUpdateListener extends Object
; jfield AndroidMediaPlayerOnBufferingUpdateListener jouter ON_BUFFERING_UPDATE androidMediaPlayerWrapperListener
; jouter AndroidMediaPlayerOnBufferingUpdateListener AndroidMediaPlayerWrapperListener
Global AndroidMediaPlayerOnBufferingUpdateListener__sinit% = 0
Function AndroidMediaPlayerOnBufferingUpdateListener__clinit%()
    If (AndroidMediaPlayerOnBufferingUpdateListener__sinit <> 0) Then
        Return 0
    EndIf
    AndroidMediaPlayerOnBufferingUpdateListener__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function AndroidMediaPlayerOnBufferingUpdateListener__initFields%(this%)
    AndroidMediaPlayerOnBufferingUpdateListener__uset_ON_BUFFERING_UPDATE(this, jr_str(jls_d5be421055de7ad5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AndroidMediaPlayerWrapperListener__init_1%(this%, p_androidMediaPlayerWrapperListener%)
    Local l_androidMediaPlayerWrapperListener%
    l_androidMediaPlayerWrapperListener = p_androidMediaPlayerWrapperListener
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidMediaPlayerWrapperListener__initFields(this)
    AndroidMediaPlayerWrapperListener__uset_androidMediaPlayerWrapperListener(this, l_androidMediaPlayerWrapperListener)
    Return 0
    Return 0
End Function
Function AndroidMediaPlayerWrapperListener__new_1%(p_androidMediaPlayerWrapperListener%)
    Local this%
    AndroidMediaPlayerWrapperListener__clinit()
    this = jnew(jcid_AndroidMediaPlayerWrapperListener, jsize_AndroidMediaPlayerWrapperListener)
    AndroidMediaPlayerWrapperListener__init_1(this, p_androidMediaPlayerWrapperListener)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AndroidMediaPlayerWrapperListener__m_onBufferingUpdate_2__pOI%(this%, p_mediaPlayer%, p_i%)
    Local l_mediaPlayer%, l_i%, l_logUtil%
    l_mediaPlayer = p_mediaPlayer
    l_i = p_i
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(l_logUtil, jm_toString_0(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_750574d50b09deeb)), l_i), jr_str(jls_0bcef9c45bd8a48e))), this, AndroidMediaPlayerWrapperListener__uget_ON_BUFFERING_UPDATE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_update_1__hS(jgetf_androidMediaPlayerWrapper(AndroidMediaPlayerWrapperListener__uget_androidMediaPlayerWrapperListener(this)), PlayerListener__sget_DEVICE_UNAVAILABLE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass AndroidMediaPlayerOnPreparedListener extends Object
; jfield AndroidMediaPlayerOnPreparedListener jouter ON_PREPARE androidMediaPlayerWrapperListener
; jouter AndroidMediaPlayerOnPreparedListener AndroidMediaPlayerWrapperListener
Global AndroidMediaPlayerOnPreparedListener__sinit% = 0
Function AndroidMediaPlayerOnPreparedListener__clinit%()
    If (AndroidMediaPlayerOnPreparedListener__sinit <> 0) Then
        Return 0
    EndIf
    AndroidMediaPlayerOnPreparedListener__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function AndroidMediaPlayerOnPreparedListener__initFields%(this%)
    AndroidMediaPlayerOnPreparedListener__uset_ON_PREPARE(this, jr_str(jls_897b87264ab112a6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AndroidMediaPlayerWrapperListener__init_1%(this%, p_androidMediaPlayerWrapperListener%)
    Local l_androidMediaPlayerWrapperListener%
    l_androidMediaPlayerWrapperListener = p_androidMediaPlayerWrapperListener
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidMediaPlayerWrapperListener__initFields(this)
    AndroidMediaPlayerWrapperListener__uset_androidMediaPlayerWrapperListener(this, l_androidMediaPlayerWrapperListener)
    Return 0
    Return 0
End Function
Function AndroidMediaPlayerWrapperListener__new_1%(p_androidMediaPlayerWrapperListener%)
    Local this%
    AndroidMediaPlayerWrapperListener__clinit()
    this = jnew(jcid_AndroidMediaPlayerWrapperListener, jsize_AndroidMediaPlayerWrapperListener)
    AndroidMediaPlayerWrapperListener__init_1(this, p_androidMediaPlayerWrapperListener)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AndroidMediaPlayerWrapperListener__m_onPrepared_1__pO%(this%, p_mp%)
    Local l_mp%, l_logUtil%, l_commonStrings%
    l_mp = p_mp
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(l_logUtil, jgetf_START(l_commonStrings), this, AndroidMediaPlayerWrapperListener__uget_ON_PREPARE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_update_1__hS(jgetf_androidMediaPlayerWrapper(AndroidMediaPlayerWrapperListener__uget_androidMediaPlayerWrapperListener(this)), PlayerListener__sget_DEVICE_AVAILABLE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass AndroidMediaPlayerOnErrorListener extends Object
; jfield AndroidMediaPlayerOnErrorListener jouter ON_ERROR androidMediaPlayerWrapperListener
; jouter AndroidMediaPlayerOnErrorListener AndroidMediaPlayerWrapperListener
Global AndroidMediaPlayerOnErrorListener__sinit% = 0
Function AndroidMediaPlayerOnErrorListener__clinit%()
    If (AndroidMediaPlayerOnErrorListener__sinit <> 0) Then
        Return 0
    EndIf
    AndroidMediaPlayerOnErrorListener__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function AndroidMediaPlayerOnErrorListener__initFields%(this%)
    AndroidMediaPlayerOnErrorListener__uset_ON_ERROR(this, jr_str(jls_f1b5f2603f0f8ae2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AndroidMediaPlayerWrapperListener__init_1%(this%, p_androidMediaPlayerWrapperListener%)
    Local l_androidMediaPlayerWrapperListener%
    l_androidMediaPlayerWrapperListener = p_androidMediaPlayerWrapperListener
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidMediaPlayerWrapperListener__initFields(this)
    AndroidMediaPlayerWrapperListener__uset_androidMediaPlayerWrapperListener(this, l_androidMediaPlayerWrapperListener)
    Return 0
    Return 0
End Function
Function AndroidMediaPlayerWrapperListener__new_1%(p_androidMediaPlayerWrapperListener%)
    Local this%
    AndroidMediaPlayerWrapperListener__clinit()
    this = jnew(jcid_AndroidMediaPlayerWrapperListener, jsize_AndroidMediaPlayerWrapperListener)
    AndroidMediaPlayerWrapperListener__init_1(this, p_androidMediaPlayerWrapperListener)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AndroidMediaPlayerWrapperListener__m_onError_3__pOII%(this%, p_mp%, p_what%, p_extra%)
    Local l_mp%, l_what%, l_extra%, l_logUtil%
    l_mp = p_mp
    l_what = p_what
    l_extra = p_extra
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(l_logUtil, jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jgetf_START_LABEL(CommonLabels__s_getInstance_0())), jr_str(jls_4f4c3ab93ef8f586)), l_what), jr_str(jls_45f0251c7c34e4cc)), l_extra)), this, AndroidMediaPlayerWrapperListener__uget_ON_ERROR(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_update_1__hS(jgetf_androidMediaPlayerWrapper(AndroidMediaPlayerWrapperListener__uget_androidMediaPlayerWrapperListener(this)), PlayerListener__sget_ERROR())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 1
    Return 0
    Return 0
End Function
; jclass AndroidMediaPlayerOnCompletionListener extends Object
; jfield AndroidMediaPlayerOnCompletionListener jouter ON_COMPLETE androidMediaPlayerWrapperListener
; jouter AndroidMediaPlayerOnCompletionListener AndroidMediaPlayerWrapperListener
Global AndroidMediaPlayerOnCompletionListener__sinit% = 0
Function AndroidMediaPlayerOnCompletionListener__clinit%()
    If (AndroidMediaPlayerOnCompletionListener__sinit <> 0) Then
        Return 0
    EndIf
    AndroidMediaPlayerOnCompletionListener__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function AndroidMediaPlayerOnCompletionListener__initFields%(this%)
    AndroidMediaPlayerOnCompletionListener__uset_ON_COMPLETE(this, jr_str(jls_460486850e43fd67))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AndroidMediaPlayerWrapperListener__init_1%(this%, p_androidMediaPlayerWrapperListener%)
    Local l_androidMediaPlayerWrapperListener%
    l_androidMediaPlayerWrapperListener = p_androidMediaPlayerWrapperListener
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidMediaPlayerWrapperListener__initFields(this)
    AndroidMediaPlayerWrapperListener__uset_androidMediaPlayerWrapperListener(this, l_androidMediaPlayerWrapperListener)
    Return 0
    Return 0
End Function
Function AndroidMediaPlayerWrapperListener__new_1%(p_androidMediaPlayerWrapperListener%)
    Local this%
    AndroidMediaPlayerWrapperListener__clinit()
    this = jnew(jcid_AndroidMediaPlayerWrapperListener, jsize_AndroidMediaPlayerWrapperListener)
    AndroidMediaPlayerWrapperListener__init_1(this, p_androidMediaPlayerWrapperListener)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AndroidMediaPlayerWrapperListener__m_onCompletion_1__pO%(this%, p_mp%)
    Local l_mp%, l_logUtil%, l_commonStrings%
    l_mp = p_mp
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(l_logUtil, jgetf_START(l_commonStrings), this, AndroidMediaPlayerWrapperListener__uget_ON_COMPLETE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_update_1__hS(jgetf_androidMediaPlayerWrapper(AndroidMediaPlayerWrapperListener__uget_androidMediaPlayerWrapperListener(this)), PlayerListener__sget_END_OF_MEDIA())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_0bcef9c45bd8a48e "%"
; jstr jls_45f0251c7c34e4cc " Extra: "
; jstr jls_460486850e43fd67 "onComplete()"
; jstr jls_4f4c3ab93ef8f586 "What: "
; jstr jls_750574d50b09deeb "Update buffer: "
; jstr jls_897b87264ab112a6 "onPrepare()"
; jstr jls_d5be421055de7ad5 "onBufferingUpdate()"
; jstr jls_f1b5f2603f0f8ae2 "onError()"

