; jpackage org.allbinary.logic.java.jar
; jclass JarUtil extends Object
; jfield JarUtil jarURL
Global JarUtil__sinit% = 0
Function JarUtil__clinit%()
    If (JarUtil__sinit <> 0) Then
        Return 0
    EndIf
    JarUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function JarUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function JarUtil__init_1%(this%, p_jarURL%)
    Local l_jarURL%
    l_jarURL = p_jarURL
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    JarUtil__initFields(this)
    JarUtil__uset_jarURL(this, l_jarURL)
    Return 0
    Return 0
End Function
Function JarUtil__new_1%(p_jarURL%)
    Local this%
    JarUtil__clinit()
    this = jnew(jcid_JarUtil, jsize_JarUtil)
    JarUtil__init_1(this, p_jarURL)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function JarUtil__m_show_0%(this%)
    Local l_cache%, l_conn%, l_jis%, l_entry%, l_offset%, l_i%, l_newcache%, l_tmp%, jt_0%, l_ex%
    l_cache = jr_newArray(1024)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_conn = jm_openConnection_0(JarUtil__uget_jarURL(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_jis = JarInputStream__new_1(jm_getInputStream_0(l_conn))
        If (jexc <> 0) Then
            Exit
        EndIf
        While (1 <> 0)
            l_entry = jm_getNextJarEntry_0(l_jis)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_entry <> 0) Then
                If (jm_isDirectory_0(l_entry) = 0) Then
                    l_offset = 0
                    l_i = 0
                    Repeat
                        l_i = jm_read_3__hAII(l_jis, l_cache, l_offset, (jr_alen(l_cache) - l_offset))
                        If Not ((l_i) <> ($FFFFFFFF)) Then Exit
                        l_offset = (l_offset + l_i)
                        If (l_offset >= jr_alen(l_cache)) Then
                            l_newcache = jr_newArray((jr_alen(l_cache) + 1024))
                            If (jexc <> 0) Then
                                Exit
                            EndIf
                            jr_arraycopy(l_cache, 0, l_newcache, 0, jr_alen(l_cache))
                            If (jexc <> 0) Then
                                Exit
                            EndIf
                            l_cache = l_newcache
                        EndIf
                    Forever
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    l_tmp = jr_newArray(l_offset)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jr_arraycopy(l_cache, 0, l_tmp, 0, l_offset)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jr_println(jm_getName_0(l_entry))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
            Else
                Exit
            EndIf
        Wend
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_IOException))
    EndIf
    If jt_0 Then
        l_ex = jexc
        jexc = 0
        jr_eprintln(jr_strOf(l_ex))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_printStackTrace_0(l_ex)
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
Function JarUtil__s_main_1__pA%(p_args%)
    Local l_args%
    JarUtil__clinit()
    l_args = p_args
    jm_show_0(JarUtil__new_1(URL__new_1(jr_str(jls_054a7026add40439))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_054a7026add40439 "file:///G:/mnt/bc/mydev/working/j2me/MiniSpaceWars/MiniSpaceWars/dist/MiniSpaceWars.jar"

