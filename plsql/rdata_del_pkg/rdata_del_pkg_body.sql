/**
 * <p>[概 要] 履歴データ削除のストアドプロシージャ本体部です。</p>
 * <p>[詳 細] パッケージ本体を実装します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Oracle11gR2</p>
 * <p>[履 歴] 2012/02/09 II-V1-5-2 新規</p>
 * <p>       2016/11/15 Mantis2248 対応</p>
 * <p>Copyright(c) 2012,2016 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * ＠author　2012/02/09  轟　鉄也　初版
 * ＠author　2016/10/13  小柳　光平　Mantis2248 対応
*/
CREATE OR REPLACE PACKAGE BODY hispurge.rdata_del_pkg IS

  /* 履歴データ削除開始処理 */
  PROCEDURE rdata_del_start(i_v_ew_flg IN VARCHAR2, i_v_rdata_del_base_date IN VARCHAR2);

  /* 遠隔制御設定グループ削除処理 */
  PROCEDURE e_remcontl_del(i_v_ew_flg IN VARCHAR2, i_v_rdata_del_base_date IN VARCHAR2);

  /* 警報履歴グループ削除処理 */
  PROCEDURE e_keihor_del(i_v_ew_flg IN VARCHAR2, i_v_rdata_del_base_date IN VARCHAR2);

  /* 蓄電池計測情報索引グループ削除処理 */
  PROCEDURE e_batt_info_idx_del(i_v_ew_flg IN VARCHAR2, i_v_rdata_del_base_date IN VARCHAR2);

  /* 操作履歴削除処理 */
  PROCEDURE e_event_del(i_v_ew_flg IN VARCHAR2, i_v_rdata_del_base_date IN VARCHAR2);

  /* 自動遠隔試験スケジュール削除処理 */
  PROCEDURE e_auto_remsiken_del(i_v_ew_flg IN VARCHAR2, i_v_rdata_del_base_date IN VARCHAR2);

  /* 遠隔試験管理削除処理 */
  PROCEDURE e_remsiken_del(i_v_ew_flg IN VARCHAR2, i_v_rdata_del_base_date IN VARCHAR2);

  /* 日報情報記録削除処理 */
  PROCEDURE e_nippo_del(i_v_ew_flg IN VARCHAR2, i_v_rdata_del_base_date IN VARCHAR2);

  /* システム警報試験管理削除処理 */
  PROCEDURE e_sys_siken_del(i_v_ew_flg IN VARCHAR2, i_v_rdata_del_base_date IN VARCHAR2);

  /* 診断削除処理 */
  PROCEDURE e_sindan_del(i_v_ew_flg IN VARCHAR2, i_v_rdata_del_base_date IN VARCHAR2);

  /* 自動劣化判定運転状態削除処理 */
  PROCEDURE e_auto_ope_del(i_v_ew_flg IN VARCHAR2, i_v_rdata_del_base_date IN VARCHAR2);

  /* 警報マスク履歴削除処理 */
  PROCEDURE e_keiho_mskr_del(i_v_ew_flg IN VARCHAR2, i_v_rdata_del_base_date IN VARCHAR2);

  /* 履歴データ削除終了処理 */
  PROCEDURE rdata_del_end;

  /* 保有期間取得処理 */
  PROCEDURE hoyu_kikan_sel(i_v_multcode_id IN VARCHAR2, i_v_code_prop IN VARCHAR2
    , i_v_group IN VARCHAR2, i_v_proc IN VARCHAR2);

  /* ログ出力処理 */
  PROCEDURE log_output(i_v_lvl IN VARCHAR2, i_v_msg_id IN VARCHAR2, i_v_msg IN VARCHAR2
    , i_v_proc IN VARCHAR2);

  /* デバッグ出力処理 */
  PROCEDURE debug_output(i_v_msg IN VARCHAR2);

  /* 東西スキーマ */
  g_v_ew_schema VARCHAR2(8) := NULL;

  /* 一時表東西スキーマ */
  g_v_ew_schema_tmp VARCHAR2(8) := NULL;

  /* 分割コミット件数 */
  g_n_bunkatsu_commit NUMBER := 0;

  /* 保有期間 */
  g_n_hoyu_kikan NUMBER := 0;

  /* システム日付 */
  g_v_sys_date VARCHAR2(32) := NULL;

  /* ログメッセージ */
  g_v_log_msg VARCHAR2(32767) := NULL;

  /* コンソールメッセージ */
  g_v_csl_msg VARCHAR2(32767) := NULL;

  /* 異常発生フラグ（0:異常発生あり、1:異常発生なし） */
  ERROR_FLG VARCHAR2(2) := '0';

  /* UTL_FILEパッケージ */
  g_log_file UTL_FILE.FILE_TYPE;

  /* 引数エラー（東西フラグ）時のユーザ定義例外(ORA-20000) */
  OVER_LIMIT20000 EXCEPTION;
  PRAGMA EXCEPTION_INIT(OVER_LIMIT20000, -20000);

  /* 汎用コードマスタ取得エラー時のユーザ定義例外(ORA-20001) */
  OVER_LIMIT20001 EXCEPTION;
  PRAGMA EXCEPTION_INIT(OVER_LIMIT20001, -20001);

  /* 例外ハンドリング用のユーザ定義例外(ORA-20999) */
  OVER_LIMIT20999 EXCEPTION;
  PRAGMA EXCEPTION_INIT(OVER_LIMIT20999, -20999);

  /* 東スキーマ */
  SCHEMA_E VARCHAR2(8)  := 'EAST';

  /* 西スキーマ */
  SCHEMA_W VARCHAR2(8)  := 'WEST';

  /* 一時表東スキーマ */
  SCHEMA_E_TMP VARCHAR2(8)  := 'WORKE';

  /* 一時表西スキーマ */
  SCHEMA_W_TMP VARCHAR2(8)  := 'WORKW';

  /* ログレベル：INFO */
  LVL_INFO VARCHAR2(8)  := 'INFO';

  /* ログレベル：WARN */
  LVL_WARN VARCHAR2(8)  := 'WARN';

  /* ログレベル：ERROR */
  LVL_ERROR VARCHAR2(8) := 'ERROR';

  /* デバッグフラグ（ON:出力あり、OFF:出力なし） ※リリース時はOFF */
  DEBUG_FLG VARCHAR2(4) := 'OFF';

  /* 共通SQL（システム日時取得） */
  g_v_sql_sys_date_sel VARCHAR2(4096) := '
    SELECT
      TO_CHAR(sysdate, ''YYYY/MM/DD||HH24:MI:SS'')
    FROM
      DUAL
    ';

  /* 共通SQL（汎用コードマスタ取得） */
  g_v_sql_e_multi_code_sel VARCHAR2(4096) := '
    SELECT
      /*+ INDEX(E_MULTIPURP_CODE E_MULTIPURP_CODE_P) <ks:rdata_del_pkg_body.sql:del> */
      TO_NUMBER(A_CODE_PROP1)
    FROM
      E_MULTIPURP_CODE
    WHERE
      A_MULTCODE_ID   = :a_multcode_id
      AND A_CODE_PROP = :a_code_prop
    ';

  /**
   * 履歴データ削除処理
   */
  PROCEDURE rdata_del(i_v_ew_flg IN VARCHAR2, i_v_rdata_del_base_date IN VARCHAR2) IS
  BEGIN


    /* 履歴データ削除開始処理を呼出す。 */
    rdata_del_start(i_v_ew_flg, i_v_rdata_del_base_date);

    /* 遠隔制御設定グループ削除処理を呼出す。 */
    e_remcontl_del(i_v_ew_flg,i_v_rdata_del_base_date);

    /* 警報履歴グループ削除処理を呼出す。 */
    e_keihor_del(i_v_ew_flg,i_v_rdata_del_base_date);

    /* 蓄電池計測情報索引グループ削除処理を呼出す。 */
    e_batt_info_idx_del(i_v_ew_flg, i_v_rdata_del_base_date);

    /* 操作履歴削除処理を呼出す。 */
    e_event_del(i_v_ew_flg, i_v_rdata_del_base_date);

    /* 自動遠隔試験スケジュール削除処理を呼出す。 */
    e_auto_remsiken_del(i_v_ew_flg, i_v_rdata_del_base_date);

    /* 遠隔試験管理削除処理を呼出す。 */
    e_remsiken_del(i_v_ew_flg, i_v_rdata_del_base_date);

    /* 日報情報記録削除処理を呼出す。 */
    e_nippo_del(i_v_ew_flg, i_v_rdata_del_base_date);

    /* システム警報試験管理削除処理を呼出す。 */
    e_sys_siken_del(i_v_ew_flg, i_v_rdata_del_base_date);

    /* 診断削除処理を呼出す。 */
    e_sindan_del(i_v_ew_flg, i_v_rdata_del_base_date);

    /* 自動劣化判定運転状態削除処理を呼出す。 */
    e_auto_ope_del(i_v_ew_flg, i_v_rdata_del_base_date);

    /* 警報マスク履歴削除処理を呼出す。 */
    e_keiho_mskr_del(i_v_ew_flg, i_v_rdata_del_base_date);

    /* 履歴データ削除終了処理を呼出す。 */
    rdata_del_end();

  EXCEPTION


    /* 例外処理済み(ORA-20999)の場合 */
    WHEN OVER_LIMIT20999 THEN

      /* ロールバック */
      ROLLBACK;

      /* 履歴データ削除終了処理を呼出す。 */
      rdata_del_end();

     /* その他予期せぬエラーの場合 */
    WHEN OTHERS THEN

      /* ロールバック */
      ROLLBACK;

      /* エラー内容をコンソールに出力する。 */
      DBMS_OUTPUT.PUT_LINE(SQLERRM);

      /* ログ出力内容を編集する。 */
      g_v_log_msg := 'イベント内容[履歴データ削除機能で異常が発生しました。]'
        || 'Oracleエラー番号・Oracleエラーメッセージ['
        || SQLERRM
        || ']補足情報[予期せぬエラー。]';

      /* ログ出力を行う。 */
      log_output(LVL_ERROR, 'LH07004', g_v_log_msg, 'rdata_del');

      /* 履歴データ削除終了処理を呼出す。 */
      rdata_del_end();


  END;

  /**
   * 履歴データ削除開始処理
   */
  PROCEDURE rdata_del_start(i_v_ew_flg IN VARCHAR2, i_v_rdata_del_base_date IN VARCHAR2) IS

  BEGIN

    /* 開始ログ出力 */

    /* ログファイル名に付与する日付を取得する。 */
    SELECT
      TO_CHAR(sysdate, 'YYYYMMDD')
    INTO
      g_v_sys_date
    FROM
      DUAL;

    /* ログファイルをオープンする */
    g_log_file := UTL_FILE.FOPEN('LOG_DIR', 'rdata_del_pkg_' || g_v_sys_date || '.log'
      , 'a', 32767);

    /*** デバッグログ出力 ***/
    debug_output('rdata_del_start start');

    /* 履歴データ削除機能開始時のログ出力内容を編集する。 */
    g_v_log_msg := 'イベント内容[履歴データ削除機能を開始します。]履歴データ削除基準日付['
      || i_v_rdata_del_base_date
      || ']東西フラグ['
      || i_v_ew_flg
      || ']';

    /* ログ出力を行う。 */
    log_output(LVL_INFO, 'LH07001', g_v_log_msg, 'rdata_del_start');


    /* 東西フラグのチェック */

    /* 東西フラグが1である場合 */
    IF i_v_ew_flg = '1' THEN

      /* 東スキーマを設定 */
      g_v_ew_schema := SCHEMA_E;

      /* 一時表東スキーマを設定 */
      g_v_ew_schema_tmp := SCHEMA_E_TMP;

    /* 東西フラグが2である場合 */
    ELSIF i_v_ew_flg = '2' THEN

      /* 西スキーマを設定 */
      g_v_ew_schema := SCHEMA_W;

      /* 西スキーマを設定 */
      g_v_ew_schema_tmp := SCHEMA_W_TMP;

    /* 上記以外の場合 */
    ELSE

      /* コンソール出力内容を編集する */
      g_v_csl_msg := 'ORA-20001: 東西フラグの値が正しくありません。';

      /* エラー内容をコンソールに出力する。 */
      DBMS_OUTPUT.PUT_LINE(g_v_csl_msg);

      /* ログ出力内容を編集する。 */
      g_v_log_msg := 'イベント内容[履歴データ削除機能で異常が発生しました]'
        || 'Oracleエラー番号・Oracleエラーメッセージ['
        || g_v_csl_msg
        || ']補足情報[東西フラグの値が適切ではありません。東西フラグ＝'
        || i_v_ew_flg
        || ']';

      /* ログ出力を行う。 */
      log_output(LVL_ERROR, 'LH07004', g_v_log_msg, 'rdata_del_start');

      /* 例外ハンドリング用の例外を発生させる。 */
      RAISE OVER_LIMIT20999;

    END IF;

    BEGIN

      /* 汎用コードマスタより分割コミット件数を取得する。 */
      EXECUTE IMMEDIATE g_v_sql_e_multi_code_sel INTO g_n_bunkatsu_commit USING '004008', '1';

    EXCEPTION

      /* 取得結果０件の場合 */
      WHEN NO_DATA_FOUND THEN

        /* コンソール出力内容を編集する */
        g_v_csl_msg := 'ORA-20000: 汎用コードマスタからの取得に失敗しました。'
          || '監視システムに問い合わせて下さい。';

        /* エラー内容をコンソールに出力する。 */
        DBMS_OUTPUT.PUT_LINE(g_v_csl_msg);

        /* ログ出力内容を編集する。 */
        g_v_log_msg := 'イベント内容[履歴データ削除機能で異常が発生しました。]'
          || 'Oracleエラー番号・Oracleエラーメッセージ['
          || g_v_csl_msg
          || ']補足情報[汎用コードマスタに分割コミット件数が設定されていません。]';

        /* ログ出力を行う。 */
        log_output(LVL_ERROR, 'LH07004', g_v_log_msg, 'rdata_del_start');

        /* 例外ハンドリング用の例外を発生させる。 */
        RAISE OVER_LIMIT20999;


      /* その他のエラーの場合 */
      WHEN OTHERS THEN

        /* エラー内容をコンソールに出力する。 */
        DBMS_OUTPUT.PUT_LINE(SQLERRM);

        /* ログ出力内容を編集する。 */
        g_v_log_msg := 'イベント内容[履歴データ削除機能で異常が発生しました。]'
          || 'Oracleエラー番号・Oracleエラーメッセージ['
          || SQLERRM
          || ']補足情報[分割コミット件数取得でエラー。]';

        /* ログ出力を行う。 */
        log_output(LVL_ERROR, 'LH07004', g_v_log_msg, 'rdata_del_start');

        /* 例外ハンドリング用の例外を発生させる。 */
        RAISE OVER_LIMIT20999;

    END;

    debug_output('分割コミット件数[' || g_n_bunkatsu_commit || ']');

    /* 分割コミット件数のチェック */

    /* 分割コミット件数が１未満である場合 */
    IF g_n_bunkatsu_commit < 1 THEN

      /* コンソール出力内容を編集する */
      g_v_csl_msg := 'ORA-20000: 汎用コードマスタからの取得に失敗しました。'
        || '監視システムに問い合わせて下さい。';

      /* エラー内容をコンソールに出力する。 */
      DBMS_OUTPUT.PUT_LINE(g_v_csl_msg);

      /* ログ出力内容を編集する。 */
      g_v_log_msg := 'イベント内容[履歴データ削除機能で異常が発生しました。]'
        || 'Oracleエラー番号・Oracleエラーメッセージ['
        || g_v_csl_msg
        || ']補足情報[汎用コードマスタに設定されている分割コミット件数の値が適切ではありません。'
        || '分割コミット件数＝'
        || g_n_bunkatsu_commit
        || ']';

      /* ログ出力を行う。 */
      log_output(LVL_ERROR, 'LH07004', g_v_log_msg, 'rdata_del_start');

      /* 例外ハンドリング用の例外を発生させる。 */
      RAISE OVER_LIMIT20999;


    END IF;

    /*** デバッグログ出力 ***/
    debug_output('rdata_del_start end');


  EXCEPTION

    /* 例外処理済み(ORA-20999)の場合 */
    WHEN OVER_LIMIT20999 THEN

      /* 例外ハンドリング用の例外を発生させる。 */
      RAISE OVER_LIMIT20999;

     /* その他予期せぬエラーの場合 */
    WHEN OTHERS THEN

      /* エラー内容をコンソールに出力する。 */
      DBMS_OUTPUT.PUT_LINE(SQLERRM);

      /* ログ出力内容を編集する。 */
      g_v_log_msg := 'イベント内容[履歴データ削除機能で異常が発生しました。]'
        || 'Oracleエラー番号・Oracleエラーメッセージ['
        || SQLERRM
        || ']補足情報[予期せぬエラー。]';

      /* ログ出力を行う。 */
      log_output(LVL_ERROR, 'LH07004', g_v_log_msg, 'rdata_del_start');

      /* 例外ハンドリング用の例外を発生させる。 */
      RAISE OVER_LIMIT20999;


  END;

  /**
   * 遠隔制御設定グループ削除処理
   */
  PROCEDURE e_remcontl_del(i_v_ew_flg IN VARCHAR2, i_v_rdata_del_base_date IN VARCHAR2) IS

  /* 一時表登録SQL */
  v_sql_tmp_ins VARCHAR2(4096);

  /* ＭＡＣＳ空調遠隔制御結果削除SQL */
  v_sql_e_macs_remcontl_k_del VARCHAR2(4096);

  /* ＭＡＣＳ空調遠隔制御設定削除SQL */
  v_sql_e_macs_remcontl_s_del VARCHAR2(4096);

  /* 一般設備遠隔制御結果削除SQL */
  v_sql_e_ipan_remcontl_k_del VARCHAR2(4096);

  /* 制御依頼削除SQL */
  v_sql_e_seigyo_req_del VARCHAR2(4096);

  /* 遠隔制御設定削除SQL */
  v_sql_e_remcontl_del VARCHAR2(4096);

  /* 削除件数・コミット済み削除件数の初期値設定 */

  /* ＭＡＣＳ空調遠隔制御結果削除件数 */
  n_e_macs_remcontl_k_del_num NUMBER := 0;

  /* ＭＡＣＳ空調遠隔制御設定削除件数 */
  n_e_macs_remcontl_s_del_num NUMBER := 0;

  /* 一般設備遠隔制御結果削除件数 */
  n_e_ipan_remcontl_k_del_num NUMBER := 0;

  /* 制御依頼削除件数 */
  n_e_seigyo_req_del_num NUMBER := 0;

  /* 遠隔制御設定削除件数 */
  n_e_remcontl_del_num NUMBER := 0;

  /* ＭＡＣＳ空調遠隔制御結果コミット済み削除件数 */
  n_e_macs_remcontl_k_cmt_num NUMBER := 0;

  /* ＭＡＣＳ空調遠隔制御設定コミット済み削除件数 */
  n_e_macs_remcontl_s_cmt_num NUMBER := 0;

  /* 一般設備遠隔制御結果コミット済み削除件数 */
  n_e_ipan_remcontl_k_cmt_num NUMBER := 0;

  /* 制御依頼コミット済み削除件数 */
  n_e_seigyo_req_cmt_num NUMBER := 0;

  /* 遠隔制御設定コミット済み削除件数 */
  n_e_remcontl_cmt_num NUMBER := 0;

  /* 履歴データ削除一時表登録件数 */
  n_e_rdata_del_tmp_ins_num NUMBER := 0;


  BEGIN

    /*** デバッグログ出力 ***/
    debug_output('e_remcontl_del start');

    /* 汎用コードマスタから、遠隔制御設定グループの保有期間を取得する。 */
    hoyu_kikan_sel('004007', '1', '遠隔制御設定グループ', 'e_remcontl_del');

    /* 履歴データ削除一時表登録SQL */
    v_sql_tmp_ins := '
      INSERT
        /*+ <ks:rdata_del_pkg_body.sql:ins> */
        INTO
          ' || g_v_ew_schema_tmp || '.E_RDATA_DEL_TMP (
        SELECT
          ER_ROWNUM.A_ENKSE_ID
        FROM
          (SELECT
             /*+ INDEX(ER1 E_REMCONTL_N4) */
             ER1.A_ENKSE_ID
           FROM
             ' || g_v_ew_schema || '.E_REMCONTL ER1
           WHERE
             ER1.A_REC_TIMESTAMP < ADD_MONTHS(TO_DATE(' || i_v_rdata_del_base_date || '000000
               , ''YYYYMMDDHH24MISS'') , -' || g_n_hoyu_kikan || ')
          ) ER_ROWNUM
        WHERE
          ROWNUM <= ' || g_n_bunkatsu_commit || '
      )
      ';

    debug_output('SQL文（履歴データ削除一時表登録）[' || v_sql_tmp_ins || ']');

    /* ＭＡＣＳ空調遠隔制御結果Ｅｎ削除SQL */
    v_sql_e_macs_remcontl_k_del := '
      DELETE
        /*+ INDEX(EMRK E_MACS_REMCONTL_K_N1) <ks:rdata_del_pkg_body.sql:del> */
      FROM
        ' || g_v_ew_schema || '.E_MACS_REMCONTL_K EMRK
      WHERE
      EMRK.A_MACS_SEIGYOS_ID IN
      (
        SELECT /*+ LEADING(ERDN) USE_NL(EMRS) INDEX(ERDN E_RDATA_DEL_TMP_P) INDEX(EMRS E_MACS_REMCONTL_S_N2) */
            EMRS.A_MACS_SEIGYOS_ID
        FROM
           ' || g_v_ew_schema_tmp || '.E_RDATA_DEL_TMP ERDN,
           ' || g_v_ew_schema || '.E_MACS_REMCONTL_S EMRS
        WHERE
              ERDN.A_RDATA_PRIM_ID = EMRS.A_ENKSE_ID
      )
      ';

    debug_output('SQL文（ＭＡＣＳ空調遠隔制御結果Ｅｎ削除）['
      || v_sql_e_macs_remcontl_k_del || ']');

    /* ＭＡＣＳ空調遠隔制御設定Ｅｎ削除SQL */
    v_sql_e_macs_remcontl_s_del := '
      DELETE
        /*+ INDEX(EMRS E_MACS_REMCONTL_S_N2) <ks:rdata_del_pkg_body.sql:del> */
      FROM
        ' || g_v_ew_schema || '.E_MACS_REMCONTL_S EMRS
      WHERE
      EXISTS (
        SELECT
          /*+ INDEX(ERDN E_RDATA_DEL_TMP_P) */
          1
        FROM
          ' || g_v_ew_schema_tmp || '.E_RDATA_DEL_TMP ERDN
        WHERE
          ERDN.A_RDATA_PRIM_ID = EMRS.A_ENKSE_ID
      )
      ';

    debug_output('SQL文（ＭＡＣＳ空調遠隔制御設定Ｅｎ削除）['
      || v_sql_e_macs_remcontl_s_del || ']');

    /* 一般設備遠隔制御結果Ｅｎ削除SQL */
    v_sql_e_ipan_remcontl_k_del := '
      DELETE
        /*+ INDEX(EIRK E_IPAN_REMCONTL_K_N1) <ks:rdata_del_pkg_body.sql:del> */
      FROM
        ' || g_v_ew_schema || '.E_IPAN_REMCONTL_K EIRK
      WHERE
      EXISTS (
        SELECT
          /*+ INDEX(ERDN E_RDATA_DEL_TMP_P) */
          1
        FROM
          ' || g_v_ew_schema_tmp || '.E_RDATA_DEL_TMP ERDN
        WHERE
          ERDN.A_RDATA_PRIM_ID = EIRK.A_ENKSE_ID
      )
      ';

    debug_output('SQL文（一般設備遠隔制御結果Ｅｎ削除）['
      || v_sql_e_ipan_remcontl_k_del || ']');

    /* 制御依頼Ｅｎ削除SQL */
    v_sql_e_seigyo_req_del := '
      DELETE
        /*+ INDEX(RSR E_SEIGYO_REQ_N1) <ks:rdata_del_pkg_body.sql:del> */
      FROM
        ' || g_v_ew_schema || '.E_SEIGYO_REQ RSR
      WHERE
      EXISTS (
        SELECT
          /*+ INDEX(ERDN E_RDATA_DEL_TMP_P) */
          1
        FROM
          ' || g_v_ew_schema_tmp || '.E_RDATA_DEL_TMP ERDN
        WHERE
          ERDN.A_RDATA_PRIM_ID = RSR.A_ENKSE_ID
      )
      ';

    debug_output('SQL文（制御依頼Ｅｎ削除）[' || v_sql_e_seigyo_req_del || ']');

    /* 遠隔制御設定Ｅｎ削除SQL */
    v_sql_e_remcontl_del := '
      DELETE
        /*+ INDEX(ER E_REMCONTL_P) <ks:rdata_del_pkg_body.sql:del> */
      FROM
        ' || g_v_ew_schema || '.E_REMCONTL ER
      WHERE
      EXISTS (
        SELECT
          /*+ INDEX(ERDN E_RDATA_DEL_TMP_P) */
          1
        FROM
          ' || g_v_ew_schema_tmp || '.E_RDATA_DEL_TMP ERDN
        WHERE
          ERDN.A_RDATA_PRIM_ID = ER.A_ENKSE_ID
      )
      ';

    debug_output('SQL文（遠隔制御設定Ｅｎ削除）[' || v_sql_e_remcontl_del || ']');

    /* 遠隔制御設定グループのＥｎレコードの削除 */
    LOOP

      BEGIN

        /* 履歴データ削除一時表に登録する。 */
        EXECUTE IMMEDIATE v_sql_tmp_ins;

      EXCEPTION

        /* エラーが発生した場合 */
        WHEN OTHERS THEN

          /* エラー内容をコンソールに出力する。 */
          DBMS_OUTPUT.PUT_LINE(SQLERRM);

          /* ログ出力内容を編集する。 */
          g_v_log_msg := 'イベント内容[履歴データ削除機能で異常が発生しました。]'
            || 'Oracleエラー番号・Oracleエラーメッセージ['
            || SQLERRM
            || ']補足情報[履歴データ削除一時表の登録でエラー。]';

          /* ログ出力を行う。 */
          log_output(LVL_ERROR, 'LH07004', g_v_log_msg, 'e_remcontl_del');

          /* 異常発生フラグをONに設定する */
          ERROR_FLG := '1';

          /* ループを抜ける。 */
          EXIT;

      END;

      /* 履歴データ削除一時表登録件数 */
      n_e_rdata_del_tmp_ins_num := SQL%ROWCOUNT;

      debug_output('履歴データ削除一時表登録件数[' || n_e_rdata_del_tmp_ins_num || ']');

      /* 履歴データ削除一時表の登録件数が0件の場合、ループを抜ける。 */
      EXIT WHEN n_e_rdata_del_tmp_ins_num = 0;

      BEGIN

        /* ＭＡＣＳ空調遠隔制御結果Ｅｎを削除する。 */
        EXECUTE IMMEDIATE v_sql_e_macs_remcontl_k_del;

      EXCEPTION

        /* エラーが発生した場合 */
        WHEN OTHERS THEN

          /* エラー内容をコンソールに出力する。 */
          DBMS_OUTPUT.PUT_LINE(SQLERRM);

          /* ログ出力内容を編集する。 */
          g_v_log_msg := 'イベント内容[履歴データ削除機能で異常が発生しました。]'
            || 'Oracleエラー番号・Oracleエラーメッセージ['
            || SQLERRM
            || ']補足情報[ＭＡＣＳ空調遠隔制御結果Ｅｎの削除でエラー。]';

          /* ログ出力を行う。 */
          log_output(LVL_ERROR, 'LH07004', g_v_log_msg, 'e_remcontl_del');

          /* 異常発生フラグをONに設定する */
          ERROR_FLG := '1';

          /* ループを抜ける。 */
          EXIT;

      END;

      /* 削除件数を格納する。 */
      n_e_macs_remcontl_k_del_num := SQL%ROWCOUNT;

      debug_output('ＭＡＣＳ空調遠隔制御結果Ｅｎのレコード削除件数['
        || n_e_macs_remcontl_k_del_num || ']');

      BEGIN

        /* ＭＡＣＳ空調遠隔制御設定Ｅｎを削除する。 */
        EXECUTE IMMEDIATE v_sql_e_macs_remcontl_s_del;

      EXCEPTION

        /* エラーが発生した場合 */
        WHEN OTHERS THEN

          /* エラー内容をコンソールに出力する。 */
          DBMS_OUTPUT.PUT_LINE(SQLERRM);

          /* ログ出力内容を編集する。 */
          g_v_log_msg := 'イベント内容[履歴データ削除機能で異常が発生しました。]'
            || 'Oracleエラー番号・Oracleエラーメッセージ['
            || SQLERRM
            || ']補足情報[ＭＡＣＳ空調遠隔制御設定Ｅｎの削除でエラー。]';

          /* ログ出力を行う。 */
          log_output(LVL_ERROR, 'LH07004', g_v_log_msg, 'e_remcontl_del');

          /* 異常発生フラグをONに設定する */
          ERROR_FLG := '1';

          /* ループを抜ける。 */
          EXIT;

      END;

      /* 削除件数を格納する。 */
      n_e_macs_remcontl_s_del_num := SQL%ROWCOUNT;

      debug_output('ＭＡＣＳ空調遠隔制御設定Ｅｎのレコード削除件数['
        || n_e_macs_remcontl_s_del_num || ']');

      BEGIN

        /* 一般設備遠隔制御結果Ｅｎを削除する。 */
        EXECUTE IMMEDIATE v_sql_e_ipan_remcontl_k_del;

      EXCEPTION

        /* エラーが発生した場合 */
        WHEN OTHERS THEN

          /* エラー内容をコンソールに出力する。 */
          DBMS_OUTPUT.PUT_LINE(SQLERRM);

          /* ログ出力内容を編集する。 */
          g_v_log_msg := 'イベント内容[履歴データ削除機能で異常が発生しました。]'
            || 'Oracleエラー番号・Oracleエラーメッセージ['
            || SQLERRM
            || ']補足情報[一般設備遠隔制御結果Ｅｎの削除でエラー。]';

          /* ログ出力を行う。 */
          log_output(LVL_ERROR, 'LH07004', g_v_log_msg, 'e_remcontl_del');

          /* 異常発生フラグをONに設定する */
          ERROR_FLG := '1';

          /* ループを抜ける。 */
          EXIT;

      END;

      /* 削除件数を格納する。 */
      n_e_ipan_remcontl_k_del_num := SQL%ROWCOUNT;

      debug_output('一般設備遠隔制御結果Ｅｎのレコード削除件数['
        || n_e_ipan_remcontl_k_del_num || ']');

      BEGIN

        /* 制御依頼Ｅｎを削除する。 */
        EXECUTE IMMEDIATE v_sql_e_seigyo_req_del;

      EXCEPTION

        /* エラーが発生した場合 */
        WHEN OTHERS THEN

          /* エラー内容をコンソールに出力する。 */
          DBMS_OUTPUT.PUT_LINE(SQLERRM);

          /* ログ出力内容を編集する。 */
          g_v_log_msg := 'イベント内容[履歴データ削除機能で異常が発生しました。]'
            || 'Oracleエラー番号・Oracleエラーメッセージ['
            || SQLERRM
            || ']補足情報[制御依頼Ｅｎの削除でエラー。]';

          /* ログ出力を行う。 */
          log_output(LVL_ERROR, 'LH07004', g_v_log_msg, 'e_remcontl_del');

          /* 異常発生フラグをONに設定する */
          ERROR_FLG := '1';

          /* ループを抜ける。 */
          EXIT;

      END;

      /* 削除件数を格納する。 */
      n_e_seigyo_req_del_num := SQL%ROWCOUNT;

      debug_output('制御依頼Ｅｎのレコード削除件数[' || n_e_seigyo_req_del_num || ']');

      BEGIN

        /* 遠隔制御設定Ｅｎを削除する。 */
        EXECUTE IMMEDIATE v_sql_e_remcontl_del;

      EXCEPTION

        /* エラーが発生した場合 */
        WHEN OTHERS THEN

          /* エラー内容をコンソールに出力する。 */
          DBMS_OUTPUT.PUT_LINE(SQLERRM);

          /* ログ出力内容を編集する。 */
          g_v_log_msg := 'イベント内容[履歴データ削除機能で異常が発生しました。]'
            || 'Oracleエラー番号・Oracleエラーメッセージ['
            || SQLERRM
            || ']補足情報[遠隔制御設定Ｅｎの削除でエラー。]';

          /* ログ出力を行う。 */
          log_output(LVL_ERROR, 'LH07004', g_v_log_msg, 'e_remcontl_del');

          /* 異常発生フラグをONに設定する */
          ERROR_FLG := '1';

          /* ループを抜ける。 */
          EXIT;

      END;

      /* 削除件数を格納する。 */
      n_e_remcontl_del_num := SQL%ROWCOUNT;

      debug_output('遠隔制御設定Ｅｎのレコード削除件数[' || n_e_remcontl_del_num || ']');

      BEGIN

        /* コミットを実施する。 */
        COMMIT;

      EXCEPTION

        /* エラーが発生した場合 */
        WHEN OTHERS THEN

          /* エラー内容をコンソールに出力する。 */
          DBMS_OUTPUT.PUT_LINE(SQLERRM);

          /* ログ出力内容を編集する。 */
          g_v_log_msg := 'イベント内容[履歴データ削除機能で異常が発生しました。]'
            || 'Oracleエラー番号・Oracleエラーメッセージ['
            || SQLERRM
            || ']補足情報[コミットでエラー。]';

          /* ログ出力を行う。 */
          log_output(LVL_ERROR, 'LH07004', g_v_log_msg, 'e_remcontl_del');

          /* 異常発生フラグをONに設定する */
          ERROR_FLG := '1';

          /* ループを抜ける。 */
          EXIT;

      END;

      /* コミット済み削除件数に削除件数を加算する。 */

      /* ＭＡＣＳ空調遠隔制御結果コミット済み削除件数 */
      n_e_macs_remcontl_k_cmt_num
        := n_e_macs_remcontl_k_cmt_num + n_e_macs_remcontl_k_del_num;

      /* ＭＡＣＳ空調遠隔制御設定コミット済み削除件数 */
      n_e_macs_remcontl_s_cmt_num
        := n_e_macs_remcontl_s_cmt_num + n_e_macs_remcontl_s_del_num;

      /* 一般設備遠隔制御結果コミット済み削除件数 */
      n_e_ipan_remcontl_k_cmt_num
        := n_e_ipan_remcontl_k_cmt_num + n_e_ipan_remcontl_k_del_num;

      /* 制御依頼コミット済み削除件数 */
      n_e_seigyo_req_cmt_num
        := n_e_seigyo_req_cmt_num + n_e_seigyo_req_del_num;

      /* 遠隔制御設定コミット済み削除件数 */
      n_e_remcontl_cmt_num
        := n_e_remcontl_cmt_num + n_e_remcontl_del_num;


    END LOOP;

    /* ログ出力内容を編集する。 */
    g_v_log_msg := 'イベント内容[遠隔制御設定グループの削除が終了しました。]'
      || '削除対象Ｅｎ名[ＭＡＣＳ空調遠隔制御結果Ｅｎ]削除レコード数['
      || n_e_macs_remcontl_k_cmt_num
      || ']';

    /* ログ出力を行う。 */
    log_output(LVL_INFO, 'LH07003', g_v_log_msg, 'e_remcontl_del');

    /* ログ出力内容を編集する。 */
    g_v_log_msg := 'イベント内容[遠隔制御設定グループの削除が終了しました。]'
      || '削除対象Ｅｎ名[ＭＡＣＳ空調遠隔制御設定Ｅｎ]削除レコード数['
      || n_e_macs_remcontl_s_cmt_num
      || ']';

    /* ログ出力を行う。 */
    log_output(LVL_INFO, 'LH07003', g_v_log_msg, 'e_remcontl_del');

    /* ログ出力内容を編集する。 */
    g_v_log_msg := 'イベント内容[遠隔制御設定グループの削除が終了しました。]'
      || '削除対象Ｅｎ名[一般設備遠隔制御結果Ｅｎ]削除レコード数['
      || n_e_ipan_remcontl_k_cmt_num
      || ']';

    /* ログ出力を行う。 */
    log_output(LVL_INFO, 'LH07003', g_v_log_msg, 'e_remcontl_del');

    /* ログ出力内容を編集する。 */
    g_v_log_msg := 'イベント内容[遠隔制御設定グループの削除が終了しました。]'
      || '削除対象Ｅｎ名[制御依頼Ｅｎ]削除レコード数['
      || n_e_seigyo_req_cmt_num
      || ']';

    /* ログ出力を行う。 */
    log_output(LVL_INFO, 'LH07003', g_v_log_msg, 'e_remcontl_del');

    /* ログ出力内容を編集する。 */
    g_v_log_msg := 'イベント内容[遠隔制御設定グループの削除が終了しました。]'
      || '削除対象Ｅｎ名[遠隔制御設定Ｅｎ]削除レコード数['
      || n_e_remcontl_cmt_num
      || ']';

    /* ログ出力を行う。 */
    log_output(LVL_INFO, 'LH07003', g_v_log_msg, 'e_remcontl_del');

    /* 異常発生フラグがONの場合 */
    IF ERROR_FLG = '1' THEN

      /* 例外ハンドリング用の例外を発生させる。 */
      RAISE OVER_LIMIT20999;

    END IF;

    /*** デバッグログ出力 ***/
    debug_output('e_remcontl_del end');

  EXCEPTION

    /* 例外処理済み(ORA-20999)の場合 */
    WHEN OVER_LIMIT20999 THEN

      /* 例外ハンドリング用の例外を発生させる。 */
      RAISE OVER_LIMIT20999;


    /* その他予期せぬエラーの場合 */
    WHEN OTHERS THEN

      /* エラー内容をコンソールに出力する。 */
      DBMS_OUTPUT.PUT_LINE(SQLERRM);

      /* ログ出力内容を編集する。 */
      g_v_log_msg := 'イベント内容[履歴データ削除機能で異常が発生しました。]'
        || 'Oracleエラー番号・Oracleエラーメッセージ['
        || SQLERRM
        || ']補足情報[予期せぬエラー。]';

      /* ログ出力を行う。 */
      log_output(LVL_ERROR, 'LH07004', g_v_log_msg, 'e_remcontl_del');

      /* 例外ハンドリング用の例外を発生させる。 */
      RAISE OVER_LIMIT20999;

  END;

  /**
   * 警報履歴グループ削除処理
   */
  PROCEDURE e_keihor_del(i_v_ew_flg IN VARCHAR2, i_v_rdata_del_base_date IN VARCHAR2) IS

  /* 一時表登録（復旧警報）SQL */
  v_sql_tmp_ins_f VARCHAR2(4096);

  /* 一時表登録（発生警報）SQL */
  v_sql_tmp_ins_h VARCHAR2(4096);

  /* 警報計測値履歴削除SQL */
  v_sql_e_kikeisokur_del VARCHAR2(4096);

  /* 時間しきい値履歴削除SQL */
  v_sql_e_time_siki_del VARCHAR2(4096);

  /* 警報確認削除SQL */
  v_sql_e_kikaku_del VARCHAR2(4096);

  /* 警報履歴削除SQL */
  v_sql_e_keihor_del VARCHAR2(4096);

  /* 警報計測値履歴削除件数 */
  n_e_kikeisokur_del_num NUMBER := 0;

  /* 時間しきい値履歴削除件数 */
  n_e_time_siki_del_num NUMBER := 0;

  /* 警報確認削除件数 */
  n_e_kikaku_del_num NUMBER := 0;

  /* 警報履歴削除件数 */
  n_e_keihor_del_num NUMBER := 0;

  /* 警報計測値履歴コミット済み削除件数 */
  n_e_kikeisokur_cmt_num NUMBER := 0;

  /* 時間しきい値履歴コミット済み削除件数 */
  n_e_time_siki_cmt_num NUMBER := 0;

  /* 警報確認コミット済み削除件数 */
  n_e_kikaku_cmt_num NUMBER := 0;

  /* 警報履歴コミット済み削除件数 */
  n_e_keihor_cmt_num NUMBER := 0;

  /* 履歴データ削除一時表登録件数 */
  n_e_rdata_del_tmp_ins_num NUMBER := 0;

  BEGIN

    /*** デバッグログ出力 ***/
    debug_output('e_keihor_del start');

    /* 汎用コードマスタから、警報履歴グループの保有期間を取得する。 */
    hoyu_kikan_sel('004007', '2', '警報履歴グループ', 'e_keihor_del');

    /* 履歴データ削除一時表登録（復旧警報）SQL */
    v_sql_tmp_ins_f := '
      INSERT
      /*+ <ks:rdata_del_pkg_body.sql:ins> */
      INTO
        ' || g_v_ew_schema_tmp || '.E_RDATA_DEL_TMP (
        SELECT
          KEIHOR_ROWNUM.A_KEIHO_ID
        FROM
         (SELECT
            /*+ INDEX(KEIHOR E_KEIHOR_N1) */
            KEIHOR.A_KEIHO_ID
          FROM
            ' || g_v_ew_schema || '.E_KEIHOR KEIHOR
          WHERE
              KEIHOR.A_KHAFU_DT < ADD_MONTHS(TO_DATE(' || i_v_rdata_del_base_date || '000000
                , ''YYYYMMDDHH24MISS''), -' || g_n_hoyu_kikan || ')
          AND
            KEIHOR.A_HE_HU_FLG = 0
          AND
            ((KEIHOR.A_MIKAKU_FLG  = 1
               AND
               KEIHOR.A_SINSETU_FLG = 0 )
             OR
               KEIHOR.A_SINSETU_FLG = 1)
          AND NOT EXISTS
            (SELECT
              1
             FROM
               ' || g_v_ew_schema || '.E_TUSHIN_MNG TUSIN
             WHERE
               KEIHOR.A_KEIHO_ID = TUSIN.A_KEIHOR_RECV_ID
            )
         ) KEIHOR_ROWNUM
        WHERE ROWNUM <= ' || g_n_bunkatsu_commit || '
      )
      ';

    debug_output('SQL文（履歴データ削除一時表登録：復旧警報）[' || v_sql_tmp_ins_f || ']');

    /* 履歴データ削除一時表登録（発生警報）SQL */
    v_sql_tmp_ins_h := '
      INSERT
        /*+ <ks:rdata_del_pkg_body.sql:ins> */
      INTO
        ' || g_v_ew_schema_tmp || '.E_RDATA_DEL_TMP(
      SELECT
       /*+ LEADING(TEMPR) USE_NL(KEIHOR) INDEX(TEMPR E_RDATA_DEL_TMP_P) INDEX(KEIHOR KEIHOR_N6) */
       KEIHOR.A_KEIHO_ID
      FROM
         ' || g_v_ew_schema || '.E_KEIHOR KEIHOR,
         ' || g_v_ew_schema_tmp || '.E_RDATA_DEL_TMP TEMPR
      WHERE
         KEIHOR.A_RECV_ID = TEMPR.A_RDATA_PRIM_ID
          AND NOT EXISTS
           (SELECT
             /*+ INDEX(TUSIN E_TUSHIN_MNG_P) */
             1
            FROM
              ' || g_v_ew_schema || '.E_TUSHIN_MNG TUSIN
            WHERE
              KEIHOR.A_KEIHO_ID = TUSIN.A_KEIHO_ID
            UNION
       SELECT
             /*+ INDEX(TUSIN E_TUSHIN_MNG_N4) */
             1
            FROM
              ' || g_v_ew_schema || '.E_TUSHIN_MNG TUSIN
            WHERE
              KEIHOR.A_KEIHO_ID = TUSIN.A_KEIHOR_GEN_ID
           )
      )
      ';

    debug_output('SQL文（履歴データ削除一時表登録：発生警報）[' || v_sql_tmp_ins_h || ']');

    /* 警報計測値履歴Ｅｎ削除SQL */
    -- Mantis2248 修正開始
    --v_sql_e_kikeisokur_del := '
      -- DELETE 
        -- /*+ INDEX(KEI E_KIKEISOKUR_N1) <ks:rdata_del_pkg_body.sql:ins> */ 
      -- FROM 
        -- ' || g_v_ew_schema || '.E_KIKEISOKUR KEI 
      -- WHERE 
        -- KEI.A_KEISOKU_GID IN ( 
          -- SELECT 
            -- /*+ LEADING(TEMPR) USE_NL(KEIHOR) INDEX(TEMPR E_RDATA_DEL_TMP_P) INDEX(KEIHOR) */ 
            -- DISTINCT 
            -- KEIHOR.A_KEISOKU_GID 
          -- FROM 
            -- ' || g_v_ew_schema_tmp || '.E_RDATA_DEL_TMP TEMPR, 
            -- ' || g_v_ew_schema || '.E_KEIHOR KEIHOR 
          -- WHERE 
            -- TEMPR.A_RDATA_PRIM_ID = KEIHOR.A_KEIHO_ID 
            -- AND NOT EXISTS 
              -- (SELECT 
                -- /*+ INDEX(KEIHOR2 E_KEIHOR_N14) */ 
                -- 1 
               -- FROM 
                 -- ' || g_v_ew_schema || '.E_KEIHOR KEIHOR2 
               -- WHERE 
                 -- KEIHOR2.A_HE_HU_FLG = 0 
               -- AND 
                 -- KEIHOR2.A_KEIHO_ID != KEIHOR.A_KEIHO_ID 
               -- AND 
                 -- KEIHOR2.A_KEISOKU_GID = KEIHOR.A_KEISOKU_GID 
              -- )
            -- AND NOT EXISTS
              -- (SELECT
                 -- /*+ LEADING(KEIHOR3) USE_NL(KEIHOR4) INDEX(KEIHOR3 E_KEIHOR_N6) INDEX(KEIHOR4  E_KEIHOR_N14) */
                 -- 2
               -- FROM
                  -- ' || g_v_ew_schema || '.E_KEIHOR KEIHOR3,
                  -- ' || g_v_ew_schema || '.E_KEIHOR KEIHOR4
               -- WHERE
                  -- KEIHOR3.A_RECV_ID = KEIHOR.A_KEIHO_ID
                   -- AND NOT EXISTS
                     -- (SELECT
                        -- /*+ INDEX(TUSIN E_TUSHIN_MNG_P) */
                        -- 1
                      -- FROM
                        -- ' || g_v_ew_schema || '.E_TUSHIN_MNG TUSIN
                      -- WHERE
                        -- KEIHOR3.A_KEIHO_ID = TUSIN.A_KEIHO_ID
                      -- UNION
                      -- SELECT
                        -- /*+ INDEX(TUSIN E_TUSHIN_MNG_N4) */
                        -- 1
                      -- FROM
                        -- ' || g_v_ew_schema || '.E_TUSHIN_MNG TUSIN
                      -- WHERE
                        -- KEIHOR3.A_KEIHO_ID = TUSIN.A_KEIHOR_GEN_ID
                     -- )
                   -- AND
                     -- KEIHOR4.A_HE_HU_FLG = 1
                   -- AND
                     -- KEIHOR3.A_KEIHO_ID != KEIHOR4.A_KEIHO_ID
                   -- AND
                     -- KEIHOR3.A_KEISOKU_GID = KEIHOR4.A_KEISOKU_GID
              -- )
      -- )
    
    v_sql_e_kikeisokur_del := '
      DELETE
        /*+ INDEX(KEI E_KIKEISOKUR_N1) <ks:rdata_del_pkg_body.sql:ins> */
      FROM
        ' || g_v_ew_schema || '.E_KIKEISOKUR KEI
      WHERE
        KEI.A_KEISOKU_GID IN (
          SELECT  
            /*+ INDEX(KEIHOR2 E_KEIHOR_N14) */
            TARGET_KEISOKU_GID.A_KEISOKU_GID
          FROM
            ' || g_v_ew_schema || '.E_KEIHOR KEIHOR2,
            (
              SELECT
                /*+ LEADING(TEMPR) USE_NL(KEIHOR1) INDEX(TEMPR E_RDATA_DEL_TMP_P) INDEX(KEIHOR1 E_KEIHOR_P) */
                KEIHOR1.A_KEISOKU_GID,
                COUNT (TEMPR.A_RDATA_PRIM_ID) KEISOKU_GID_COUNT
              FROM
                ' || g_v_ew_schema_tmp || '.E_RDATA_DEL_TMP TEMPR,
                ' || g_v_ew_schema || '.E_KEIHOR KEIHOR1
              WHERE
                TEMPR.A_RDATA_PRIM_ID = KEIHOR1.A_KEIHO_ID
              GROUP BY
                KEIHOR1.A_KEISOKU_GID
            ) TARGET_KEISOKU_GID
          WHERE
            KEIHOR2.A_KEISOKU_GID = TARGET_KEISOKU_GID.A_KEISOKU_GID
          GROUP BY
            TARGET_KEISOKU_GID.A_KEISOKU_GID,
            TARGET_KEISOKU_GID.KEISOKU_GID_COUNT
          HAVING
            COUNT (KEIHOR2.A_KEIHO_ID) <= TARGET_KEISOKU_GID.KEISOKU_GID_COUNT
        )
      ';
    -- Mantis2248 修正終了

    debug_output('SQL文（警報計測値履歴Ｅｎ削除）[' || v_sql_e_kikeisokur_del || ']');

    /* 時間しきい値履歴Ｅｎ削除SQL */
    v_sql_e_time_siki_del := '
      DELETE
        /*+ INDEX(SIKI E_TIME_SIKI_P) <ks:rdata_del_pkg_body.sql:del> */
      FROM
       ' || g_v_ew_schema || '.E_TIME_SIKI SIKI
      WHERE
       EXISTS
       (SELECT
         /*+ INDEX(TEMPR E_RDATA_DEL_TMP_P) */
         1
        FROM
          ' || g_v_ew_schema_tmp || '.E_RDATA_DEL_TMP TEMPR
        WHERE
          TEMPR.A_RDATA_PRIM_ID = SIKI.A_KEIHO_ID
       )
      ';

    debug_output('SQL文（時間しきい値履歴Ｅｎ削除）[' || v_sql_e_time_siki_del || ']');

    /* 警報確認Ｅｎ削除SQL */
    v_sql_e_kikaku_del := '
      DELETE
        /*+ INDEX(KIKAKU E_KIKAKU_N1) <ks:rdata_del_pkg_body.sql:del> */
      FROM
        ' || g_v_ew_schema || '.E_KIKAKU KIKAKU
      WHERE
        EXISTS
        (SELECT
          /*+ INDEX(TEMPR E_RDATA_DEL_TMP_P) */
          1
         FROM
           ' || g_v_ew_schema_tmp || '.E_RDATA_DEL_TMP TEMPR
         WHERE
           TEMPR.A_RDATA_PRIM_ID = KIKAKU.A_KEIHO_ID
        )
      ';

    debug_output('SQL文（警報確認Ｅｎ削除）[' || v_sql_e_kikaku_del || ']');

    /* 警報履歴Ｅｎ削除SQL */
    v_sql_e_keihor_del := '
      DELETE
        /*+ INDEX(KEIHOR E_KEIHOR_P) <ks:rdata_del_pkg_body.sql:del> */
      FROM
        ' || g_v_ew_schema || '.E_KEIHOR KEIHOR
      WHERE
        EXISTS
        (SELECT
           /*+ INDEX(TEMPR E_RDATA_DEL_TMP_P) */
           1
         FROM
           ' || g_v_ew_schema_tmp || '.E_RDATA_DEL_TMP TEMPR
         WHERE
           TEMPR.A_RDATA_PRIM_ID = KEIHOR.A_KEIHO_ID
        )
      ';

    debug_output('SQL文（警報履歴Ｅｎ削除）[' || v_sql_e_keihor_del || ']');

    /* 警報履歴グループのＥｎレコードの削除 */
    LOOP

      BEGIN

        /* 履歴データ削除一時表に登録する。（復旧警報） */
        EXECUTE IMMEDIATE v_sql_tmp_ins_f;

      EXCEPTION

        /* エラーが発生した場合 */
        WHEN OTHERS THEN

          /* エラー内容をコンソールに出力する。 */
          DBMS_OUTPUT.PUT_LINE(SQLERRM);

          /* ログ出力内容を編集する。 */
          g_v_log_msg := 'イベント内容[履歴データ削除機能で異常が発生しました。]'
            || 'Oracleエラー番号・Oracleエラーメッセージ['
            || SQLERRM
            || ']補足情報[復旧警報の履歴データ削除一時表の登録でエラー。]';

          /* ログ出力を行う。 */
          log_output(LVL_ERROR, 'LH07004', g_v_log_msg, 'e_keihor_del');

          /* 異常発生フラグをONに設定する */
          ERROR_FLG := '1';

          /* ループを抜ける。 */
          EXIT;

      END;

      /* 履歴データ削除一時表登録件数 */
      n_e_rdata_del_tmp_ins_num := SQL%ROWCOUNT;

      debug_output('履歴データ削除一時表登録件数（復旧警報）['
        || n_e_rdata_del_tmp_ins_num || ']');

      /* 履歴データ削除一時表の登録件数が0件の場合、ループを抜ける。 */
      EXIT WHEN n_e_rdata_del_tmp_ins_num = 0;

      BEGIN

        /* 履歴データ削除一時表に登録する。（発生警報） */
        EXECUTE IMMEDIATE v_sql_tmp_ins_h;

      EXCEPTION

        /* エラーが発生した場合 */
        WHEN OTHERS THEN

          /* エラー内容をコンソールに出力する。 */
          DBMS_OUTPUT.PUT_LINE(SQLERRM);

          /* ログ出力内容を編集する。 */
          g_v_log_msg := 'イベント内容[履歴データ削除機能で異常が発生しました。]'
            || 'Oracleエラー番号・Oracleエラーメッセージ['
            || SQLERRM
            || ']補足情報[発生警報の履歴データ削除一時表の登録でエラー。]';

          /* ログ出力を行う。 */
          log_output(LVL_ERROR, 'LH07004', g_v_log_msg, 'e_keihor_del');

          /* 異常発生フラグをONに設定する */
          ERROR_FLG := '1';

          /* ループを抜ける。 */
          EXIT;

      END;

      /* 履歴データ削除一時表登録件数 */
      n_e_rdata_del_tmp_ins_num := SQL%ROWCOUNT;

      debug_output('履歴データ削除一時表登録件数（発生警報）['
        || n_e_rdata_del_tmp_ins_num || ']');

      BEGIN

        /* 警報計測値履歴Ｅｎを削除する。 */
        EXECUTE IMMEDIATE v_sql_e_kikeisokur_del;

      EXCEPTION

        /* エラーが発生した場合 */
        WHEN OTHERS THEN

          /* エラー内容をコンソールに出力する。 */
          DBMS_OUTPUT.PUT_LINE(SQLERRM);

          /* ログ出力内容を編集する。 */
          g_v_log_msg := 'イベント内容[履歴データ削除機能で異常が発生しました。]'
            || 'Oracleエラー番号・Oracleエラーメッセージ['
            || SQLERRM
            || ']補足情報[警報計測値履歴Ｅｎの削除でエラー。]';

          /* ログ出力を行う。 */
          log_output(LVL_ERROR, 'LH07004', g_v_log_msg, 'e_keihor_del');

          /* 異常発生フラグをONに設定する */
          ERROR_FLG := '1';

          /* ループを抜ける。 */
          EXIT;

      END;

      /* 削除件数を格納する。 */
      n_e_kikeisokur_del_num := SQL%ROWCOUNT;

      debug_output('警報計測値履歴Ｅｎのレコード削除件数[' || n_e_kikeisokur_del_num || ']');

      BEGIN

        /* 時間しきい値履歴Ｅｎを削除する。 */
        EXECUTE IMMEDIATE v_sql_e_time_siki_del;

      EXCEPTION

        /* エラーが発生した場合 */
        WHEN OTHERS THEN

          /* エラー内容をコンソールに出力する。 */
          DBMS_OUTPUT.PUT_LINE(SQLERRM);

          /* ログ出力内容を編集する。 */
          g_v_log_msg := 'イベント内容[履歴データ削除機能で異常が発生しました。]'
            || 'Oracleエラー番号・Oracleエラーメッセージ['
            || SQLERRM
            || ']補足情報[時間しきい値履歴Ｅｎの削除でエラー。]';

          /* ログ出力を行う。 */
          log_output(LVL_ERROR, 'LH07004', g_v_log_msg, 'e_keihor_del');

            /* 異常発生フラグをONに設定する */
            ERROR_FLG := '1';

          /* ループを抜ける。 */
          EXIT;

      END;

      /* 削除件数を格納する。 */
      n_e_time_siki_del_num := SQL%ROWCOUNT;

      debug_output('時間しきい値履歴Ｅｎのレコード削除件数[' || n_e_time_siki_del_num || ']');

      BEGIN

        /* 警報確認Ｅｎを削除する。 */
        EXECUTE IMMEDIATE v_sql_e_kikaku_del;

      EXCEPTION

        /* エラーが発生した場合 */
        WHEN OTHERS THEN

          /* エラー内容をコンソールに出力する。 */
          DBMS_OUTPUT.PUT_LINE(SQLERRM);

          /* ログ出力内容を編集する。 */
          g_v_log_msg := 'イベント内容[履歴データ削除機能で異常が発生しました。]'
            || 'Oracleエラー番号・Oracleエラーメッセージ['
            || SQLERRM
            || ']補足情報[警報確認Ｅｎの削除でエラー。]';

          /* ログ出力を行う。 */
          log_output(LVL_ERROR, 'LH07004', g_v_log_msg, 'e_keihor_del');

          /* 異常発生フラグをONに設定する */
          ERROR_FLG := '1';

          /* ループを抜ける。 */
          EXIT;

      END;

      /* 削除件数を格納する。 */
      n_e_kikaku_del_num := SQL%ROWCOUNT;

      debug_output('警報確認Ｅｎのレコード削除件数[' || n_e_kikaku_del_num || ']');

      BEGIN

        /* 警報履歴Ｅｎを削除する。 */
        EXECUTE IMMEDIATE v_sql_e_keihor_del;

      EXCEPTION

        /* エラーが発生した場合 */
        WHEN OTHERS THEN

          /* エラー内容をコンソールに出力する。 */
          DBMS_OUTPUT.PUT_LINE(SQLERRM);

          /* ログ出力内容を編集する。 */
          g_v_log_msg := 'イベント内容[履歴データ削除機能で異常が発生しました。]'
            || 'Oracleエラー番号・Oracleエラーメッセージ['
            || SQLERRM
            || ']補足情報[警報履歴Ｅｎの削除でエラー。]';

          /* ログ出力を行う。 */
          log_output(LVL_ERROR, 'LH07004', g_v_log_msg, 'e_keihor_del');

          /* 異常発生フラグをONに設定する */
          ERROR_FLG := '1';

          /* ループを抜ける。 */
          EXIT;

      END;

      /* 削除件数を格納する。 */
      n_e_keihor_del_num := SQL%ROWCOUNT;

      debug_output('警報履歴Ｅｎのレコード削除件数[' || n_e_keihor_del_num || ']');

      BEGIN

        /* コミットを実施する。 */
        COMMIT;

      EXCEPTION

        /* エラーが発生した場合 */
        WHEN OTHERS THEN

          /* エラー内容をコンソールに出力する。 */
          DBMS_OUTPUT.PUT_LINE(SQLERRM);

          /* ログ出力内容を編集する。 */
          g_v_log_msg := 'イベント内容[履歴データ削除機能で異常が発生しました。]'
            || 'Oracleエラー番号・Oracleエラーメッセージ['
            || SQLERRM
            || ']補足情報[コミットでエラー。]';

          /* ログ出力を行う。 */
          log_output(LVL_ERROR, 'LH07004', g_v_log_msg, 'e_keihor_del');

          /* 異常発生フラグをONに設定する */
          ERROR_FLG := '1';

          /* ループを抜ける。 */
          EXIT;

      END;

      /* コミット済み削除件数に削除件数を加算する。 */

      /* 警報計測値履歴コミット済み削除件数 */
      n_e_kikeisokur_cmt_num
        := n_e_kikeisokur_cmt_num + n_e_kikeisokur_del_num;

      /* 時間しきい値履歴コミット済み削除件数 */
      n_e_time_siki_cmt_num
        := n_e_time_siki_cmt_num + n_e_time_siki_del_num;

      /* 警報確認コミット済み削除件数 */
      n_e_kikaku_cmt_num
        := n_e_kikaku_cmt_num + n_e_kikaku_del_num;

      /* 警報履歴コミット済み削除件数 */
      n_e_keihor_cmt_num
        := n_e_keihor_cmt_num + n_e_keihor_del_num;



    END LOOP;

    /* ログ出力内容を編集する。 */
    g_v_log_msg := 'イベント内容[警報履歴グループの削除が終了しました。]'
      || '削除対象Ｅｎ名[警報計測値履歴Ｅｎ]削除レコード数['
      || n_e_kikeisokur_cmt_num
      || ']';

    /* ログ出力を行う。 */
    log_output(LVL_INFO, 'LH07003', g_v_log_msg, 'e_keihor_del');

    /* ログ出力内容を編集する。 */
    g_v_log_msg := 'イベント内容[警報履歴グループの削除が終了しました。]'
      || '削除対象Ｅｎ名[時間しきい値履歴Ｅｎ]削除レコード数['
      || n_e_time_siki_cmt_num
      || ']';

    /* ログ出力を行う。 */
    log_output(LVL_INFO, 'LH07003', g_v_log_msg, 'e_keihor_del');

    /* ログ出力内容を編集する。 */
    g_v_log_msg := 'イベント内容[警報履歴グループの削除が終了しました。]'
      || '削除対象Ｅｎ名[警報確認Ｅｎ]削除レコード数['
      || n_e_kikaku_cmt_num
      || ']';

    /* ログ出力を行う。 */
    log_output(LVL_INFO, 'LH07003', g_v_log_msg, 'e_keihor_del');

    /* ログ出力内容を編集する。 */
    g_v_log_msg := 'イベント内容[警報履歴グループの削除が終了しました。]'
      || '削除対象Ｅｎ名[警報履歴Ｅｎ]削除レコード数['
      || n_e_keihor_cmt_num
      || ']';

    /* ログ出力を行う。 */
    log_output(LVL_INFO, 'LH07003', g_v_log_msg, 'e_keihor_del');

    /* 異常発生フラグがONの場合 */
    IF ERROR_FLG = '1' THEN

      /* 例外ハンドリング用の例外を発生させる。 */
      RAISE OVER_LIMIT20999;

    END IF;

    /*** デバッグログ出力 ***/
    debug_output('e_keihor_del end');

  EXCEPTION

    /* 例外処理済み(ORA-20999)の場合 */
    WHEN OVER_LIMIT20999 THEN

      /* 例外ハンドリング用の例外を発生させる。 */
      RAISE OVER_LIMIT20999;


    /* その他予期せぬエラーの場合 */
    WHEN OTHERS THEN

      /* エラー内容をコンソールに出力する。 */
      DBMS_OUTPUT.PUT_LINE(SQLERRM);

      /* ログ出力内容を編集する。 */
      g_v_log_msg := 'イベント内容[履歴データ削除機能で異常が発生しました。]'
        || 'Oracleエラー番号・Oracleエラーメッセージ['
        || SQLERRM
        || ']補足情報[予期せぬエラー。]';

      /* ログ出力を行う。 */
      log_output(LVL_ERROR, 'LH07004', g_v_log_msg, 'e_keihor_del');

      /* 例外ハンドリング用の例外を発生させる。 */
      RAISE OVER_LIMIT20999;

  END;

  /**
   * 蓄電池計測情報索引グループ削除処理
   */
  PROCEDURE e_batt_info_idx_del(i_v_ew_flg IN VARCHAR2, i_v_rdata_del_base_date IN VARCHAR2) IS

  /* 一時表登録SQL */
  v_sql_tmp_ins VARCHAR2(4096);

  /* 蓄電池計測情報記録削除SQL */
  v_sql_e_batt_info_del VARCHAR2(4096);

  /* 蓄電池計測情報索引削除SQL */
  v_sql_e_batt_info_index_del VARCHAR2(4096);

  /* 削除件数・コミット済み削除件数の初期値設定 */

  /* 蓄電池計測情報記録削除件数 */
  n_e_batt_info_del_num NUMBER := 0;

  /* 蓄電池計測情報索引削除件数 */
  n_e_batt_info_index_del_num NUMBER := 0;

  /* 蓄電池計測情報記録コミット済み削除件数 */
  n_e_batt_info_cmt_num NUMBER := 0;

  /* 蓄電池計測情報索引コミット済み削除件数 */
  n_e_batt_info_idx_cmt_num NUMBER := 0;

  /* 履歴データ削除一時表登録件数 */
  n_e_rdata_del_tmp_ins_num NUMBER := 0;


  BEGIN

    /*** デバッグログ出力 ***/
    debug_output('e_batt_info_idx_del start');

    /* 汎用コードマスタから、蓄電池計測情報索引グループの保有期間を取得する。 */
    hoyu_kikan_sel('004007', '3', '蓄電池計測情報索引グループ', 'e_batt_info_idx_del');

    /* 履歴データ削除一時表登録SQL */
    v_sql_tmp_ins := '
      INSERT
        /*+ <ks:rdata_del_pkg_body.sql:ins> */
      INTO
        ' || g_v_ew_schema_tmp || '.E_RDATA_DEL_TMP(
        SELECT
          EBII_ROWNUM.A_BATT_INFO_IDX_ID
        FROM
          (SELECT
             /*+ INDEX_SS(EBII E_BATT_INFO_IDX_U1) */
             EBII.A_BATT_INFO_IDX_ID
           FROM
             ' || g_v_ew_schema || '.E_BATT_INFO_IDX EBII
           WHERE
             EBII.A_SYU_MDT < ADD_MONTHS(TO_DATE(' || i_v_rdata_del_base_date || '000000
               , ''YYYYMMDDHH24MISS''), -' || g_n_hoyu_kikan || ')
          ) EBII_ROWNUM
        WHERE
          ROWNUM <= '|| g_n_bunkatsu_commit ||'
      )
      ';

    debug_output('SQL文（履歴データ削除一時表登録）[' || v_sql_tmp_ins || ']');

    /* 蓄電池計測情報記録Ｅｎ削除SQL */
    v_sql_e_batt_info_del := '
      DELETE
        /*+ INDEX(EBINF E_BATT_INFO_N1) <ks:rdata_del_pkg_body.sql:del> */
      FROM
        ' || g_v_ew_schema || '.E_BATT_INFO EBINF
      WHERE
      EXISTS (
        SELECT
          /*+ INDEX(ERDN E_RDATA_DEL_TMP_P) */
          1
        FROM
          ' || g_v_ew_schema_tmp || '.E_RDATA_DEL_TMP ERDN
        WHERE
          ERDN.A_RDATA_PRIM_ID = EBINF.A_BATT_INFO_IDX_ID
      )
      ';

    debug_output('SQL文（蓄電池計測情報記録Ｅｎ削除）[' || v_sql_e_batt_info_del || ']');

    /* 蓄電池計測情報索引Ｅｎ削除SQL */
    v_sql_e_batt_info_index_del := '
      DELETE
        /*+ INDEX(EBII E_BATT_INFO_IDX_P) <ks:rdata_del_pkg_body.sql:del> */
      FROM
        ' || g_v_ew_schema || '.E_BATT_INFO_IDX EBII
      WHERE
      EXISTS (
        SELECT
          /*+ INDEX(ERDN E_RDATA_DEL_TMP_P) */
          1
        FROM
          ' || g_v_ew_schema_tmp || '.E_RDATA_DEL_TMP ERDN
        WHERE
          ERDN.A_RDATA_PRIM_ID = EBII.A_BATT_INFO_IDX_ID
      )
      ';

    debug_output('SQL文（蓄電池計測情報索引Ｅｎ削除）[' || v_sql_e_batt_info_index_del || ']');


    /* 蓄電池計測情報索引グループのＥｎレコードの削除 */
    LOOP

      BEGIN

        /* 履歴データ削除一時表に登録する。 */
        EXECUTE IMMEDIATE v_sql_tmp_ins;

      EXCEPTION

        /* エラーが発生した場合 */
        WHEN OTHERS THEN

          /* エラー内容をコンソールに出力する。 */
          DBMS_OUTPUT.PUT_LINE(SQLERRM);

          /* ログ出力内容を編集する。 */
          g_v_log_msg := 'イベント内容[履歴データ削除機能で異常が発生しました。]'
            || 'Oracleエラー番号・Oracleエラーメッセージ['
            || SQLERRM
            || ']補足情報[履歴データ削除一時表の登録でエラー。]';

          /* ログ出力を行う。 */
          log_output(LVL_ERROR, 'LH07004', g_v_log_msg, 'e_batt_info_idx_del');

          /* 異常発生フラグをONに設定する */
          ERROR_FLG := '1';

          /* ループを抜ける。 */
          EXIT;

      END;

      /* 履歴データ削除一時表登録件数 */
      n_e_rdata_del_tmp_ins_num := SQL%ROWCOUNT;

      debug_output('履歴データ削除一時表登録件数[' || n_e_rdata_del_tmp_ins_num || ']');

      /* 履歴データ削除一時表の登録件数が0件の場合、ループを抜ける。 */
      EXIT WHEN n_e_rdata_del_tmp_ins_num = 0;

      BEGIN

        /* 蓄電池計測情報記録Ｅｎを削除する。 */
        EXECUTE IMMEDIATE v_sql_e_batt_info_del;

      EXCEPTION

        /* エラーが発生した場合 */
        WHEN OTHERS THEN

          /* エラー内容をコンソールに出力する。 */
          DBMS_OUTPUT.PUT_LINE(SQLERRM);

          /* ログ出力内容を編集する。 */
          g_v_log_msg := 'イベント内容[履歴データ削除機能で異常が発生しました。]'
            || 'Oracleエラー番号・Oracleエラーメッセージ['
            || SQLERRM
            || ']補足情報[蓄電池計測情報記録Ｅｎの削除でエラー。]';

          /* ログ出力を行う。 */
          log_output(LVL_ERROR, 'LH07004', g_v_log_msg, 'e_batt_info_idx_del');

          /* 異常発生フラグをONに設定する */
          ERROR_FLG := '1';

          /* ループを抜ける。 */
          EXIT;

      END;

      /* 削除件数を格納する。 */
      n_e_batt_info_del_num := SQL%ROWCOUNT;

      debug_output('蓄電池計測情報記録Ｅｎのレコード削除件数[' || n_e_batt_info_del_num || ']');

      BEGIN

        /* 蓄電池計測情報索引Ｅｎを削除する。 */
        EXECUTE IMMEDIATE v_sql_e_batt_info_index_del;

      EXCEPTION

        /* エラーが発生した場合 */
        WHEN OTHERS THEN

          /* エラー内容をコンソールに出力する。 */
          DBMS_OUTPUT.PUT_LINE(SQLERRM);

          /* ログ出力内容を編集する。 */
          g_v_log_msg := 'イベント内容[履歴データ削除機能で異常が発生しました。]'
            || 'Oracleエラー番号・Oracleエラーメッセージ['
            || SQLERRM
            || ']補足情報[蓄電池計測情報索引Ｅｎの削除でエラー。]';

          /* ログ出力を行う。 */
          log_output(LVL_ERROR, 'LH07004', g_v_log_msg, 'e_batt_info_idx_del');

          /* 異常発生フラグをONに設定する */
          ERROR_FLG := '1';

          /* ループを抜ける。 */
          EXIT;

      END;

      /* 削除件数を格納する。 */
      n_e_batt_info_index_del_num := SQL%ROWCOUNT;

      debug_output('蓄電池計測情報索引Ｅｎのレコード削除件数['
        || n_e_batt_info_index_del_num || ']');

      BEGIN

        /* コミットを実施する。 */
        COMMIT;

      EXCEPTION

        /* エラーが発生した場合 */
        WHEN OTHERS THEN

          /* エラー内容をコンソールに出力する。 */
          DBMS_OUTPUT.PUT_LINE(SQLERRM);

          /* ログ出力内容を編集する。 */
          g_v_log_msg := 'イベント内容[履歴データ削除機能で異常が発生しました。]'
            || 'Oracleエラー番号・Oracleエラーメッセージ['
            || SQLERRM
            || ']補足情報[コミットでエラー。]';

          /* ログ出力を行う。 */
          log_output(LVL_ERROR, 'LH07004', g_v_log_msg, 'e_batt_info_idx_del');

          /* 異常発生フラグをONに設定する */
          ERROR_FLG := '1';

          /* ループを抜ける。 */
          EXIT;

      END;

      /* コミット済み削除件数に削除件数を加算する。 */

      /* 蓄電池計測情報記録コミット済み削除件数 */
      n_e_batt_info_cmt_num
        := n_e_batt_info_cmt_num + n_e_batt_info_del_num;

      /* 蓄電池計測情報索引コミット済み削除件数 */
      n_e_batt_info_idx_cmt_num
        := n_e_batt_info_idx_cmt_num + n_e_batt_info_index_del_num;

    END LOOP;

    /* ログ出力内容を編集する。 */
    g_v_log_msg := 'イベント内容[蓄電池計測情報索引グループの削除が終了しました。]'
      || '削除対象Ｅｎ名[蓄電池計測情報記録Ｅｎ]削除レコード数['
      || n_e_batt_info_cmt_num
      || ']';

    /* ログ出力を行う。 */
    log_output(LVL_INFO, 'LH07003', g_v_log_msg, 'e_batt_info_idx_del');

    /* ログ出力内容を編集する。 */
    g_v_log_msg := 'イベント内容[蓄電池計測情報索引グループの削除が終了しました。]'
      || '削除対象Ｅｎ名[蓄電池計測情報索引Ｅｎ]削除レコード数['
      || n_e_batt_info_idx_cmt_num
      || ']';

    /* ログ出力を行う。 */
    log_output(LVL_INFO, 'LH07003', g_v_log_msg, 'e_batt_info_idx_del');

    /* 異常発生フラグがONの場合 */
    IF ERROR_FLG = '1' THEN

      /* 例外ハンドリング用の例外を発生させる。 */
      RAISE OVER_LIMIT20999;

    END IF;

    /*** デバッグログ出力 ***/
    debug_output('e_batt_info_idx_del end');

  EXCEPTION

    /* 例外処理済み(ORA-20999)の場合 */
    WHEN OVER_LIMIT20999 THEN

      /* 例外ハンドリング用の例外を発生させる。 */
      RAISE OVER_LIMIT20999;


    /* その他予期せぬエラーの場合 */
    WHEN OTHERS THEN

      /* エラー内容をコンソールに出力する。 */
      DBMS_OUTPUT.PUT_LINE(SQLERRM);

      /* ログ出力内容を編集する。 */
      g_v_log_msg := 'イベント内容[履歴データ削除機能で異常が発生しました。]'
        || 'Oracleエラー番号・Oracleエラーメッセージ['
        || SQLERRM
        || ']補足情報[予期せぬエラー。]';

      /* ログ出力を行う。 */
      log_output(LVL_ERROR, 'LH07004', g_v_log_msg, 'e_batt_info_idx_del');

      /* 例外ハンドリング用の例外を発生させる。 */
      RAISE OVER_LIMIT20999;

  END;

  /**
   * 操作履歴削除処理
   */
  PROCEDURE e_event_del(i_v_ew_flg IN VARCHAR2, i_v_rdata_del_base_date IN VARCHAR2) IS

  /* 操作履歴削除SQL */
  v_sql_e_event_del VARCHAR2(4096);

  /* 削除件数・コミット済み削除件数の初期値設定 */

  /* 操作履歴削除件数 */
  n_e_event_del_num NUMBER := 0;

  /* 操作履歴コミット済み削除件数 */
  n_e_event_cmt_num NUMBER := 0;

  BEGIN

    /*** デバッグログ出力 ***/
    debug_output('e_event_del start');

    /* 汎用コードマスタから、操作履歴の保有期間を取得する。 */
    hoyu_kikan_sel('004007', '4', '操作履歴', 'e_event_del');

    /* 操作履歴Ｅｎ削除SQL */
    v_sql_e_event_del := '
      DELETE
        /*+ INDEX(EV1 E_EVENT_P) <ks:rdata_del_pkg_body.sql:del> */
      FROM ' || g_v_ew_schema || '.E_EVENT EV1
      WHERE EXISTS (
        SELECT
          1
        FROM
          (SELECT
             /*+ INDEX(EV E_EVENT_N1) */
             EV.A_IBNT_ID
           FROM
             ' || g_v_ew_schema || '.E_EVENT EV
           WHERE
             EV.A_EVENT_DT < ADD_MONTHS(TO_DATE(' || i_v_rdata_del_base_date || '000000
               , ''YYYYMMDDHH24MISS''), -' || g_n_hoyu_kikan || ')
           AND
             ROWNUM <= '|| g_n_bunkatsu_commit ||'
          ) ER_ROWNUM
        WHERE
          EV1.A_IBNT_ID = ER_ROWNUM.A_IBNT_ID
      )
      ';

    debug_output('SQL文（操作履歴Ｅｎ削除）[' || v_sql_e_event_del || ']');

    /* 操作履歴のＥｎレコードの削除 */
    LOOP

      BEGIN

        /* 操作履歴Ｅｎを削除する。 */
        EXECUTE IMMEDIATE v_sql_e_event_del;

      EXCEPTION

        /* エラーが発生した場合 */
        WHEN OTHERS THEN

          /* エラー内容をコンソールに出力する。 */
          DBMS_OUTPUT.PUT_LINE(SQLERRM);

          /* ログ出力内容を編集する。 */
          g_v_log_msg := 'イベント内容[履歴データ削除機能で異常が発生しました。]'
            || 'Oracleエラー番号・Oracleエラーメッセージ['
            || SQLERRM
            || ']補足情報[操作履歴Ｅｎの削除でエラー。]';

          /* ログ出力を行う。 */
          log_output(LVL_ERROR, 'LH07004', g_v_log_msg, 'e_event_del');

          /* 異常発生フラグをONに設定する */
          ERROR_FLG := '1';

          /* ループを抜ける。 */
          EXIT;

      END;

      /* 削除件数を格納する。 */
      n_e_event_del_num := SQL%ROWCOUNT;

      debug_output('操作履歴Ｅｎのレコード削除件数[' || n_e_event_del_num || ']');

      /* 削除件数が0件の場合、ループを抜ける。 */
      EXIT WHEN n_e_event_del_num = 0;

      BEGIN

        /* コミットを実施する。 */
        COMMIT;

      EXCEPTION

        /* エラーが発生した場合 */
        WHEN OTHERS THEN

          /* エラー内容をコンソールに出力する。 */
          DBMS_OUTPUT.PUT_LINE(SQLERRM);

          /* ログ出力内容を編集する。 */
          g_v_log_msg := 'イベント内容[履歴データ削除機能で異常が発生しました。]'
            || 'Oracleエラー番号・Oracleエラーメッセージ['
            || SQLERRM
            || ']補足情報[コミットでエラー。]';

          /* ログ出力を行う。 */
          log_output(LVL_ERROR, 'LH07004', g_v_log_msg, 'e_event_del');

          /* 異常発生フラグをONに設定する */
          ERROR_FLG := '1';

          /* ループを抜ける。 */
          EXIT;

      END;

      /* コミット済み削除件数に削除件数を加算する。 */

      /* 操作履歴コミット済み削除件数 */
      n_e_event_cmt_num
        := n_e_event_cmt_num + n_e_event_del_num;

    END LOOP;

    /* ログ出力内容を編集する。 */
    g_v_log_msg := 'イベント内容[操作履歴の削除が終了しました。]'
      || '削除対象Ｅｎ名[操作履歴Ｅｎ]削除レコード数['
      || n_e_event_cmt_num
      || ']';

    /* ログ出力を行う。 */
    log_output(LVL_INFO, 'LH07003', g_v_log_msg, 'e_event_del');

    /* 異常発生フラグがONの場合 */
    IF ERROR_FLG = '1' THEN

      /* 例外ハンドリング用の例外を発生させる。 */
      RAISE OVER_LIMIT20999;

    END IF;

    /*** デバッグログ出力 ***/
    debug_output('e_event_del end');

  EXCEPTION

    /* 例外処理済み(ORA-20999)の場合 */
    WHEN OVER_LIMIT20999 THEN

      /* 例外ハンドリング用の例外を発生させる。 */
      RAISE OVER_LIMIT20999;


    /* その他予期せぬエラーの場合 */
    WHEN OTHERS THEN

      /* エラー内容をコンソールに出力する。 */
      DBMS_OUTPUT.PUT_LINE(SQLERRM);

      /* ログ出力内容を編集する。 */
      g_v_log_msg := 'イベント内容[履歴データ削除機能で異常が発生しました。]'
        || 'Oracleエラー番号・Oracleエラーメッセージ['
        || SQLERRM
        || ']補足情報[予期せぬエラー。]';

      /* ログ出力を行う。 */
      log_output(LVL_ERROR, 'LH07004', g_v_log_msg, 'e_event_del');

      /* 例外ハンドリング用の例外を発生させる。 */
      RAISE OVER_LIMIT20999;

  END;

  /**
   * 自動遠隔試験スケジュール削除処理
   */
  PROCEDURE e_auto_remsiken_del(i_v_ew_flg IN VARCHAR2, i_v_rdata_del_base_date IN VARCHAR2) IS

  /* 自動遠隔試験スケジュール削除SQL */
  v_sql_e_auto_remsiken_del VARCHAR2(4096);

  /* 削除件数・コミット済み削除件数の初期値設定 */

  /* 自動遠隔試験スケジュール削除件数 */
  n_e_auto_remsiken_del_num NUMBER := 0;

  /* 自動遠隔試験スケジュールコミット済み削除件数 */
  n_e_auto_remsiken_cmt_num NUMBER := 0;

  BEGIN

    /*** デバッグログ出力 ***/
    debug_output('e_auto_remsiken_del start');

    /* 汎用コードマスタから、自動遠隔試験スケジュールの保有期間を取得する。 */
    hoyu_kikan_sel('004007', '5', '自動遠隔試験スケジュール', 'e_auto_remsiken_del');

    /* 自動遠隔試験スケジュールＥｎ削除SQL */
    v_sql_e_auto_remsiken_del := '
      DELETE
        /*+ INDEX(EAREM1 E_AUTO_REMSIKEN_P) <ks:rdata_del_pkg_body.sql:del> */
      FROM ' || g_v_ew_schema || '.E_AUTO_REMSIKEN EAREM1
      WHERE EXISTS (
        SELECT 1
        FROM
          (SELECT
             /*+ INDEX(EAREM E_AUTO_REMSIKEN_N3) */
             EAREM.A_AUTO_REM_ID
           FROM
             ' || g_v_ew_schema || '.E_AUTO_REMSIKEN EAREM
           WHERE
             EAREM.A_END_MDT < ADD_MONTHS(TO_DATE(' || i_v_rdata_del_base_date || '000000
               , ''YYYYMMDDHH24MISS''), -' || g_n_hoyu_kikan || ')
           AND
             ROWNUM <= '|| g_n_bunkatsu_commit ||'
          ) EAREM_ROWNUM
        WHERE
          EAREM_ROWNUM.A_AUTO_REM_ID = EAREM1.A_AUTO_REM_ID
      )
            ';

    debug_output('SQL文（自動遠隔試験スケジュールＥｎ削除）['
      || v_sql_e_auto_remsiken_del || ']');

    /* 自動遠隔試験スケジュールのＥｎレコードの削除 */
    LOOP

      BEGIN

        /* 自動遠隔試験スケジュールＥｎを削除する。 */
        EXECUTE IMMEDIATE v_sql_e_auto_remsiken_del;

      EXCEPTION

        /* エラーが発生した場合 */
        WHEN OTHERS THEN

          /* エラー内容をコンソールに出力する。 */
          DBMS_OUTPUT.PUT_LINE(SQLERRM);

          /* ログ出力内容を編集する。 */
          g_v_log_msg := 'イベント内容[履歴データ削除機能で異常が発生しました。]'
            || 'Oracleエラー番号・Oracleエラーメッセージ['
            || SQLERRM
            || ']補足情報[自動遠隔試験スケジュールＥｎの削除でエラー。]';

          /* ログ出力を行う。 */
          log_output(LVL_ERROR, 'LH07004', g_v_log_msg, 'e_auto_remsiken_del');

          /* 異常発生フラグをONに設定する */
          ERROR_FLG := '1';

          /* ループを抜ける。 */
          EXIT;

      END;

      /* 削除件数を格納する。 */
      n_e_auto_remsiken_del_num := SQL%ROWCOUNT;

      debug_output('自動遠隔試験スケジュールＥｎのレコード削除件数['
        || n_e_auto_remsiken_del_num || ']');

      /* 削除件数が0件の場合、ループを抜ける。 */
      EXIT WHEN n_e_auto_remsiken_del_num = 0;

      BEGIN

        /* コミットを実施する。 */
        COMMIT;

      EXCEPTION

        /* エラーが発生した場合 */
        WHEN OTHERS THEN

          /* エラー内容をコンソールに出力する。 */
          DBMS_OUTPUT.PUT_LINE(SQLERRM);

          /* ログ出力内容を編集する。 */
          g_v_log_msg := 'イベント内容[履歴データ削除機能で異常が発生しました。]'
            || 'Oracleエラー番号・Oracleエラーメッセージ['
            || SQLERRM
            || ']補足情報[コミットでエラー。]';

          /* ログ出力を行う。 */
          log_output(LVL_ERROR, 'LH07004', g_v_log_msg, 'e_auto_remsiken_del');

          /* 異常発生フラグをONに設定する */
          ERROR_FLG := '1';

          /* ループを抜ける。 */
          EXIT;

      END;

      /* コミット済み削除件数に削除件数を加算する。 */

      /* 自動遠隔試験スケジュールコミット済み削除件数 */
      n_e_auto_remsiken_cmt_num
        := n_e_auto_remsiken_cmt_num + n_e_auto_remsiken_del_num;

    END LOOP;

    /* ログ出力内容を編集する。 */
    g_v_log_msg := 'イベント内容[自動遠隔試験スケジュールの削除が終了しました。]'
      || '削除対象Ｅｎ名[自動遠隔試験スケジュールＥｎ]削除レコード数['
      || n_e_auto_remsiken_cmt_num
      || ']';

    /* ログ出力を行う。 */
    log_output(LVL_INFO, 'LH07003', g_v_log_msg, 'e_auto_remsiken_del');

    /* 異常発生フラグがONの場合 */
    IF ERROR_FLG = '1' THEN

      /* 例外ハンドリング用の例外を発生させる。 */
      RAISE OVER_LIMIT20999;

    END IF;

    /*** デバッグログ出力 ***/
    debug_output('e_auto_remsiken_del end');

  EXCEPTION

    /* 例外処理済み(ORA-20999)の場合 */
    WHEN OVER_LIMIT20999 THEN

      /* 例外ハンドリング用の例外を発生させる。 */
      RAISE OVER_LIMIT20999;


    /* その他予期せぬエラーの場合 */
    WHEN OTHERS THEN

      /* エラー内容をコンソールに出力する。 */
      DBMS_OUTPUT.PUT_LINE(SQLERRM);

      /* ログ出力内容を編集する。 */
      g_v_log_msg := 'イベント内容[履歴データ削除機能で異常が発生しました。]'
        || 'Oracleエラー番号・Oracleエラーメッセージ['
        || SQLERRM
        || ']補足情報[予期せぬエラー。]';

      /* ログ出力を行う。 */
      log_output(LVL_ERROR, 'LH07004', g_v_log_msg, 'e_auto_remsiken_del');

      /* 例外ハンドリング用の例外を発生させる。 */
      RAISE OVER_LIMIT20999;

  END;

  /**
   * 遠隔試験管理削除処理
   */
  PROCEDURE e_remsiken_del(i_v_ew_flg IN VARCHAR2, i_v_rdata_del_base_date IN VARCHAR2) IS

  /* 遠隔試験管理削除SQL */
  v_sql_e_auto_remsiken_del VARCHAR2(4096);

  /* 削除件数・コミット済み削除件数の初期値設定 */

  /* 遠隔試験管理削除件数 */
  n_e_auto_remsiken_del_num NUMBER := 0;

  /* 遠隔試験管理コミット済み削除件数 */
  n_e_auto_remsiken_cmt_num NUMBER := 0;

  BEGIN

    /*** デバッグログ出力 ***/
    debug_output('e_auto_remsiken_del start');

    /* 汎用コードマスタから、遠隔試験管理の保有期間を取得する。 */
    hoyu_kikan_sel('004007', '6', '遠隔試験管理', 'e_auto_remsiken_del');

    /* 遠隔試験管理Ｅｎ削除SQL */
    v_sql_e_auto_remsiken_del := '
      DELETE
        /*+ INDEX(EREM1 E_REMSIKEN_P) <ks:rdata_del_pkg_body.sql:del> */
      FROM ' || g_v_ew_schema || '.E_REMSIKEN EREM1
      WHERE EXISTS (
        SELECT 1
        FROM
          (SELECT
            /*+ INDEX(EREM E_REMSIKEN_N4) */
             EREM.A_ENSKN_ID
           FROM
             ' || g_v_ew_schema || '.E_REMSIKEN EREM
           WHERE
             EREM.A_JIKKOU_DT < ADD_MONTHS(TO_DATE(' || i_v_rdata_del_base_date || '000000
               , ''YYYYMMDDHH24MISS''), -' || g_n_hoyu_kikan || ')
           AND
             ROWNUM <= '|| g_n_bunkatsu_commit ||'
          ) EREM_ROWNUM
        WHERE
          EREM_ROWNUM.A_ENSKN_ID = EREM1.A_ENSKN_ID
      )
      ';

    debug_output('SQL文（遠隔試験管理Ｅｎ削除）[' || v_sql_e_auto_remsiken_del || ']');

    /* 遠隔試験管理のＥｎレコードの削除 */
    LOOP

      BEGIN

        /* 遠隔試験管理Ｅｎを削除する。 */
        EXECUTE IMMEDIATE v_sql_e_auto_remsiken_del;

      EXCEPTION

        /* エラーが発生した場合 */
        WHEN OTHERS THEN

          /* エラー内容をコンソールに出力する。 */
          DBMS_OUTPUT.PUT_LINE(SQLERRM);

          /* ログ出力内容を編集する。 */
          g_v_log_msg := 'イベント内容[履歴データ削除機能で異常が発生しました。]'
            || 'Oracleエラー番号・Oracleエラーメッセージ['
            || SQLERRM
            || ']補足情報[遠隔試験管理Ｅｎの削除でエラー。]';

          /* ログ出力を行う。 */
          log_output(LVL_ERROR, 'LH07004', g_v_log_msg, 'e_auto_remsiken_del');

          /* 異常発生フラグをONに設定する */
          ERROR_FLG := '1';

          /* ループを抜ける。 */
          EXIT;

      END;

      /* 削除件数を格納する。 */
      n_e_auto_remsiken_del_num := SQL%ROWCOUNT;

      debug_output('遠隔試験管理Ｅｎのレコード削除件数[' || n_e_auto_remsiken_del_num || ']');

      /* 削除件数が0件の場合、ループを抜ける。 */
      EXIT WHEN n_e_auto_remsiken_del_num = 0;

      BEGIN

        /* コミットを実施する。 */
        COMMIT;

      EXCEPTION

        /* エラーが発生した場合 */
        WHEN OTHERS THEN

          /* エラー内容をコンソールに出力する。 */
          DBMS_OUTPUT.PUT_LINE(SQLERRM);

          /* ログ出力内容を編集する。 */
          g_v_log_msg := 'イベント内容[履歴データ削除機能で異常が発生しました。]'
            || 'Oracleエラー番号・Oracleエラーメッセージ['
            || SQLERRM
            || ']補足情報[コミットでエラー。]';

          /* ログ出力を行う。 */
          log_output(LVL_ERROR, 'LH07004', g_v_log_msg, 'e_auto_remsiken_del');

          /* 異常発生フラグをONに設定する */
          ERROR_FLG := '1';

          /* ループを抜ける。 */
          EXIT;

      END;

      /* コミット済み削除件数に削除件数を加算する。 */

      /* 遠隔試験管理コミット済み削除件数 */
      n_e_auto_remsiken_cmt_num
        := n_e_auto_remsiken_cmt_num + n_e_auto_remsiken_del_num;

    END LOOP;

    /* ログ出力内容を編集する。 */
    g_v_log_msg := 'イベント内容[遠隔試験管理の削除が終了しました。]'
      || '削除対象Ｅｎ名[遠隔試験管理Ｅｎ]削除レコード数['
      || n_e_auto_remsiken_cmt_num
      || ']';

    /* ログ出力を行う。 */
    log_output(LVL_INFO, 'LH07003', g_v_log_msg, 'e_auto_remsiken_del');

    /* 異常発生フラグがONの場合 */
    IF ERROR_FLG = '1' THEN

      /* 例外ハンドリング用の例外を発生させる。 */
      RAISE OVER_LIMIT20999;

    END IF;

    /*** デバッグログ出力 ***/
    debug_output('e_auto_remsiken_del end');

  EXCEPTION

    /* 例外処理済み(ORA-20999)の場合 */
    WHEN OVER_LIMIT20999 THEN

      /* 例外ハンドリング用の例外を発生させる。 */
      RAISE OVER_LIMIT20999;


    /* その他予期せぬエラーの場合 */
    WHEN OTHERS THEN

      /* エラー内容をコンソールに出力する。 */
      DBMS_OUTPUT.PUT_LINE(SQLERRM);

      /* ログ出力内容を編集する。 */
      g_v_log_msg := 'イベント内容[履歴データ削除機能で異常が発生しました。]'
        || 'Oracleエラー番号・Oracleエラーメッセージ['
        || SQLERRM
        || ']補足情報[予期せぬエラー。]';

      /* ログ出力を行う。 */
      log_output(LVL_ERROR, 'LH07004', g_v_log_msg, 'e_auto_remsiken_del');

      /* 例外ハンドリング用の例外を発生させる。 */
      RAISE OVER_LIMIT20999;

  END;

  /**
   * 日報情報記録削除処理
   */
  PROCEDURE e_nippo_del(i_v_ew_flg IN VARCHAR2, i_v_rdata_del_base_date IN VARCHAR2) IS

  /* 日報情報記録削除SQL */
  v_sql_e_nippo_del VARCHAR2(4096);

  /* 削除件数・コミット済み削除件数の初期値設定 */

  /* 日報情報記録削除件数 */
  n_e_nippo_del_num NUMBER := 0;

  /* 日報情報記録コミット済み削除件数 */
  n_e_nippo_cmt_num NUMBER := 0;

  BEGIN

    /*** デバッグログ出力 ***/
    debug_output('e_nippo_del start');

    /* 汎用コードマスタから、日報情報記録の保有期間を取得する。 */
    hoyu_kikan_sel('004007', '7', '日報情報記録', 'e_nippo_del');

    /* 日報情報記録Ｅｎ削除SQL */
    v_sql_e_nippo_del := '
      DELETE
        /*+ INDEX(ENI E_NIPPO_P) <ks:rdata_del_pkg_body.sql:del> */
      FROM ' || g_v_ew_schema || '.E_NIPPO ENI1
      WHERE EXISTS (
        SELECT 1
        FROM
          (SELECT
             /*+ INDEX(ENI E_NIPPO_N2) */
             ENI.A_NIPPO_KIROKU_ID
           FROM
             ' || g_v_ew_schema || '.E_NIPPO ENI
           WHERE
             ENI.A_KEISOKU_DT < ADD_MONTHS(TO_DATE(' || i_v_rdata_del_base_date || '000000
               , ''YYYYMMDDHH24MISS''), -' || g_n_hoyu_kikan || ')
           AND
             ROWNUM <= '|| g_n_bunkatsu_commit ||'
          ) ENI_ROWNUM
        WHERE
          ENI_ROWNUM.A_NIPPO_KIROKU_ID = ENI1.A_NIPPO_KIROKU_ID
      )
      ';

    debug_output('SQL文（日報情報記録Ｅｎ削除）[' || v_sql_e_nippo_del || ']');

    /* 日報情報記録のＥｎレコードの削除 */
    LOOP

      BEGIN

        /* 日報情報記録Ｅｎを削除する。 */
        EXECUTE IMMEDIATE v_sql_e_nippo_del;

      EXCEPTION

        /* エラーが発生した場合 */
        WHEN OTHERS THEN

          /* エラー内容をコンソールに出力する。 */
          DBMS_OUTPUT.PUT_LINE(SQLERRM);

          /* ログ出力内容を編集する。 */
          g_v_log_msg := 'イベント内容[履歴データ削除機能で異常が発生しました。]'
            || 'Oracleエラー番号・Oracleエラーメッセージ['
            || SQLERRM
            || ']補足情報[日報情報記録Ｅｎの削除でエラー。]';

          /* ログ出力を行う。 */
          log_output(LVL_ERROR, 'LH07004', g_v_log_msg, 'e_nippo_del');

          /* 異常発生フラグをONに設定する */
          ERROR_FLG := '1';

          /* ループを抜ける。 */
          EXIT;

      END;

      /* 削除件数を格納する。 */
      n_e_nippo_del_num := SQL%ROWCOUNT;

      debug_output('日報情報記録Ｅｎのレコード削除件数[' || n_e_nippo_del_num || ']');

      /* 削除件数が0件の場合、ループを抜ける。 */
      EXIT WHEN n_e_nippo_del_num = 0;

      BEGIN

        /* コミットを実施する。 */
        COMMIT;

      EXCEPTION

        /* エラーが発生した場合 */
        WHEN OTHERS THEN

          /* エラー内容をコンソールに出力する。 */
          DBMS_OUTPUT.PUT_LINE(SQLERRM);

          /* ログ出力内容を編集する。 */
          g_v_log_msg := 'イベント内容[履歴データ削除機能で異常が発生しました。]'
            || 'Oracleエラー番号・Oracleエラーメッセージ['
            || SQLERRM
            || ']補足情報[コミットでエラー。]';

          /* ログ出力を行う。 */
          log_output(LVL_ERROR, 'LH07004', g_v_log_msg, 'e_nippo_del');

          /* 異常発生フラグをONに設定する */
          ERROR_FLG := '1';

          /* ループを抜ける。 */
          EXIT;

      END;

      /* コミット済み削除件数に削除件数を加算する。 */

      /* 日報情報記録コミット済み削除件数 */
      n_e_nippo_cmt_num
        := n_e_nippo_cmt_num + n_e_nippo_del_num;

    END LOOP;

    /* ログ出力内容を編集する。 */
    g_v_log_msg := 'イベント内容[日報情報記録の削除が終了しました。]'
      || '削除対象Ｅｎ名[日報情報記録Ｅｎ]削除レコード数['
      || n_e_nippo_cmt_num
      || ']';

    /* ログ出力を行う。 */
    log_output(LVL_INFO, 'LH07003', g_v_log_msg, 'e_nippo_del');

    /* 異常発生フラグがONの場合 */
    IF ERROR_FLG = '1' THEN

      /* 例外ハンドリング用の例外を発生させる。 */
      RAISE OVER_LIMIT20999;

    END IF;

    /*** デバッグログ出力 ***/
    debug_output('e_nippo_del end');

  EXCEPTION

    /* 例外処理済み(ORA-20999)の場合 */
    WHEN OVER_LIMIT20999 THEN

      /* 例外ハンドリング用の例外を発生させる。 */
      RAISE OVER_LIMIT20999;


    /* その他予期せぬエラーの場合 */
    WHEN OTHERS THEN

      /* エラー内容をコンソールに出力する。 */
      DBMS_OUTPUT.PUT_LINE(SQLERRM);

      /* ログ出力内容を編集する。 */
      g_v_log_msg := 'イベント内容[履歴データ削除機能で異常が発生しました。]'
        || 'Oracleエラー番号・Oracleエラーメッセージ['
        || SQLERRM
        || ']補足情報[予期せぬエラー。]';

      /* ログ出力を行う。 */
      log_output(LVL_ERROR, 'LH07004', g_v_log_msg, 'e_nippo_del');

      /* 例外ハンドリング用の例外を発生させる。 */
      RAISE OVER_LIMIT20999;

  END;


  /**
   * システム警報試験管理削除処理
   */
  PROCEDURE e_sys_siken_del(i_v_ew_flg IN VARCHAR2, i_v_rdata_del_base_date IN VARCHAR2) IS

  /* システム警報試験管理削除SQL */
  v_sql_e_sys_siken_del VARCHAR2(4096);

  /* 削除件数・コミット済み削除件数の初期値設定 */

  /* システム警報試験管理削除件数 */
  n_e_sys_siken_del_num NUMBER := 0;

  /* システム警報試験管理コミット済み削除件数 */
  n_e_sys_siken_cmt_num NUMBER := 0;

  BEGIN

    /*** デバッグログ出力 ***/
    debug_output('e_sys_siken_del start');

    /* 汎用コードマスタから、システム警報試験管理の保有期間を取得する。 */
    hoyu_kikan_sel('004007', '8', 'システム警報試験管理', 'e_sys_siken_del');

    /* システム警報試験管理Ｅｎ削除SQL */
    v_sql_e_sys_siken_del := '
      DELETE
        /*+ INDEX(ESS1 E_SYS_SIKEN_P) <ks:rdata_del_pkg_body.sql:del> */
      FROM ' || g_v_ew_schema || '.E_SYS_SIKEN ESS1
      WHERE EXISTS (
        SELECT 1
        FROM
          (SELECT
             /*+ INDEX_SS(ESS E_SYS_SIKEN_N2) */
             ESS.A_SYTSK_ID
           FROM
             ' || g_v_ew_schema || '.E_SYS_SIKEN ESS
           WHERE
             ESS.A_SIKEN_YOKYU_DT < ADD_MONTHS(TO_DATE(' || i_v_rdata_del_base_date || '000000
               , ''YYYYMMDDHH24MISS''), -' || g_n_hoyu_kikan || ')
           AND
             ROWNUM <= '|| g_n_bunkatsu_commit ||'
          ) ESS_ROWNUM
        WHERE
          ESS_ROWNUM.A_SYTSK_ID = ESS1.A_SYTSK_ID
      )
      ';

    debug_output('SQL文（システム警報試験管理Ｅｎ削除）[' || v_sql_e_sys_siken_del || ']');

    /* システム警報試験管理のＥｎレコードの削除 */
    LOOP

      BEGIN

        /* システム警報試験管理Ｅｎを削除する。 */
        EXECUTE IMMEDIATE v_sql_e_sys_siken_del;

      EXCEPTION

        /* エラーが発生した場合 */
        WHEN OTHERS THEN

          /* エラー内容をコンソールに出力する。 */
          DBMS_OUTPUT.PUT_LINE(SQLERRM);

          /* ログ出力内容を編集する。 */
          g_v_log_msg := 'イベント内容[履歴データ削除機能で異常が発生しました。]'
            || 'Oracleエラー番号・Oracleエラーメッセージ['
            || SQLERRM
            || ']補足情報[システム警報試験管理Ｅｎの削除でエラー。]';

          /* ログ出力を行う。 */
          log_output(LVL_ERROR, 'LH07004', g_v_log_msg, 'e_sys_siken_del');

          /* 異常発生フラグをONに設定する */
          ERROR_FLG := '1';

          /* ループを抜ける。 */
          EXIT;

      END;

      /* 削除件数を格納する。 */
      n_e_sys_siken_del_num := SQL%ROWCOUNT;

      debug_output('システム警報試験管理Ｅｎのレコード削除件数['
        || n_e_sys_siken_del_num || ']');

      /* 削除件数が0件の場合、ループを抜ける。 */
      EXIT WHEN n_e_sys_siken_del_num = 0;

      BEGIN

        /* コミットを実施する。 */
        COMMIT;

      EXCEPTION

        /* エラーが発生した場合 */
        WHEN OTHERS THEN

          /* エラー内容をコンソールに出力する。 */
          DBMS_OUTPUT.PUT_LINE(SQLERRM);

          /* ログ出力内容を編集する。 */
          g_v_log_msg := 'イベント内容[履歴データ削除機能で異常が発生しました。]'
            || 'Oracleエラー番号・Oracleエラーメッセージ['
            || SQLERRM
            || ']補足情報[コミットでエラー。]';

          /* ログ出力を行う。 */
          log_output(LVL_ERROR, 'LH07004', g_v_log_msg, 'e_sys_siken_del');

          /* 異常発生フラグをONに設定する */
          ERROR_FLG := '1';

          /* ループを抜ける。 */
          EXIT;

      END;

      /* コミット済み削除件数に削除件数を加算する。 */

      /* システム警報試験管理コミット済み削除件数 */
      n_e_sys_siken_cmt_num
        := n_e_sys_siken_cmt_num + n_e_sys_siken_del_num;

    END LOOP;

    /* ログ出力内容を編集する。 */
    g_v_log_msg := 'イベント内容[システム警報試験管理の削除が終了しました。]'
      || '削除対象Ｅｎ名[システム警報試験管理Ｅｎ]削除レコード数['
      || n_e_sys_siken_cmt_num
      || ']';

    /* ログ出力を行う。 */
    log_output(LVL_INFO, 'LH07003', g_v_log_msg, 'e_sys_siken_del');

    /* 異常発生フラグがONの場合 */
    IF ERROR_FLG = '1' THEN

      /* 例外ハンドリング用の例外を発生させる。 */
      RAISE OVER_LIMIT20999;

    END IF;

    /*** デバッグログ出力 ***/
    debug_output('e_sys_siken_del end');

  EXCEPTION

    /* 例外処理済み(ORA-20999)の場合 */
    WHEN OVER_LIMIT20999 THEN

      /* 例外ハンドリング用の例外を発生させる。 */
      RAISE OVER_LIMIT20999;


    /* その他予期せぬエラーの場合 */
    WHEN OTHERS THEN

      /* エラー内容をコンソールに出力する。 */
      DBMS_OUTPUT.PUT_LINE(SQLERRM);

      /* ログ出力内容を編集する。 */
      g_v_log_msg := 'イベント内容[履歴データ削除機能で異常が発生しました。]'
        || 'Oracleエラー番号・Oracleエラーメッセージ['
        || SQLERRM
        || ']補足情報[予期せぬエラー。]';

      /* ログ出力を行う。 */
      log_output(LVL_ERROR, 'LH07004', g_v_log_msg, 'e_sys_siken_del');

      /* 例外ハンドリング用の例外を発生させる。 */
      RAISE OVER_LIMIT20999;

  END;

  /**
   * 診断削除処理
   */
  PROCEDURE e_sindan_del(i_v_ew_flg IN VARCHAR2, i_v_rdata_del_base_date IN VARCHAR2) IS

  /* 診断削除SQL */
  v_sql_e_sindan_del VARCHAR2(4096);

  /* 削除件数・コミット済み削除件数の初期値設定 */

  /* 診断削除件数 */
  n_e_sindan_del_num NUMBER := 0;

  /* 診断コミット済み削除件数 */
  n_e_sindan_cmt_num NUMBER := 0;

  BEGIN

    /*** デバッグログ出力 ***/
    debug_output('e_sindan_del start');

    /* 汎用コードマスタから、診断の保有期間を取得する。 */
    hoyu_kikan_sel('004007', '9', '診断', 'e_sindan_del');

    /* 診断Ｅｎ削除SQL */
    v_sql_e_sindan_del := '
      DELETE
        /*+ INDEX(ESIN1 E_SINDAN_P) <ks:rdata_del_pkg_body.sql:del> */
      FROM ' || g_v_ew_schema || '.E_SINDAN ESIN1
      WHERE EXISTS (
        SELECT 1
        FROM
          (
          SELECT
            /*+ INDEX(ESIN E_SINDAN_N5) */
            ESIN.A_SINDAN_ID
          FROM
            ' || g_v_ew_schema || '.E_SINDAN ESIN
          WHERE
            ESIN.A_REC_TIMESTAMP < ADD_MONTHS(TO_DATE(' || i_v_rdata_del_base_date || '000000
              , ''YYYYMMDDHH24MISS''), -' || g_n_hoyu_kikan || ')
          AND
            ROWNUM <= '|| g_n_bunkatsu_commit ||'
          AND NOT EXISTS (
              SELECT
                /*+ INDEX(EAR E_AUTO_REMSIKEN_N2) */
                1
              FROM
                ' || g_v_ew_schema || '.E_AUTO_REMSIKEN EAR
              WHERE
                EAR.A_SHINDAN_G = ESIN.A_SHINDAN_G
              )
          AND NOT EXISTS (
              SELECT
                /*+ INDEX(EK E_KEIHOR_N15) */
                1
              FROM
                ' || g_v_ew_schema || '.E_KEIHOR EK
              WHERE
                EK.A_SHINDAN_G = ESIN.A_SHINDAN_G
              )
          AND NOT EXISTS (
              SELECT
                /*+ INDEX(ER E_REMSIKEN_N3) */
                1
              FROM
                ' || g_v_ew_schema || '.E_REMSIKEN ER
              WHERE
                ER.A_SHINDAN_G = ESIN.A_SHINDAN_G
              )
          ) ESIN_ROWNUM
        WHERE
          ESIN_ROWNUM.A_SINDAN_ID = ESIN1.A_SINDAN_ID
      )
      ';

    debug_output('SQL文（診断Ｅｎ削除）[' || v_sql_e_sindan_del || ']');

    /* 診断のＥｎレコードの削除 */
    LOOP

      BEGIN

        /* 診断Ｅｎを削除する。 */
        EXECUTE IMMEDIATE v_sql_e_sindan_del;

      EXCEPTION

        /* エラーが発生した場合 */
        WHEN OTHERS THEN

          /* エラー内容をコンソールに出力する。 */
          DBMS_OUTPUT.PUT_LINE(SQLERRM);

          /* ログ出力内容を編集する。 */
          g_v_log_msg := 'イベント内容[履歴データ削除機能で異常が発生しました。]'
            || 'Oracleエラー番号・Oracleエラーメッセージ['
            || SQLERRM
            || ']補足情報[診断Ｅｎの削除でエラー。]';

          /* ログ出力を行う。 */
          log_output(LVL_ERROR, 'LH07004', g_v_log_msg, 'e_sindan_del');

          /* 異常発生フラグをONに設定する */
          ERROR_FLG := '1';

          /* ループを抜ける。 */
          EXIT;

      END;

      /* 削除件数を格納する。 */
      n_e_sindan_del_num := SQL%ROWCOUNT;

      debug_output('診断Ｅｎのレコード削除件数[' || n_e_sindan_del_num || ']');

      /* 削除件数が0件の場合、ループを抜ける。 */
      EXIT WHEN n_e_sindan_del_num = 0;

      BEGIN

        /* コミットを実施する。 */
        COMMIT;

      EXCEPTION

        /* エラーが発生した場合 */
        WHEN OTHERS THEN

          /* エラー内容をコンソールに出力する。 */
          DBMS_OUTPUT.PUT_LINE(SQLERRM);

          /* ログ出力内容を編集する。 */
          g_v_log_msg := 'イベント内容[履歴データ削除機能で異常が発生しました。]'
            || 'Oracleエラー番号・Oracleエラーメッセージ['
            || SQLERRM
            || ']補足情報[コミットでエラー。]';

          /* ログ出力を行う。 */
          log_output(LVL_ERROR, 'LH07004', g_v_log_msg, 'e_sindan_del');

          /* 異常発生フラグをONに設定する */
          ERROR_FLG := '1';

          /* ループを抜ける。 */
          EXIT;

      END;

      /* コミット済み削除件数に削除件数を加算する。 */

      /* 診断コミット済み削除件数 */
      n_e_sindan_cmt_num
        := n_e_sindan_cmt_num + n_e_sindan_del_num;

    END LOOP;

    /* ログ出力内容を編集する。 */
    g_v_log_msg := 'イベント内容[診断の削除が終了しました。]'
      || '削除対象Ｅｎ名[診断Ｅｎ]削除レコード数['
      || n_e_sindan_cmt_num
      || ']';

    /* ログ出力を行う。 */
    log_output(LVL_INFO, 'LH07003', g_v_log_msg, 'e_sindan_del');

    /* 異常発生フラグがONの場合 */
    IF ERROR_FLG = '1' THEN

      /* 例外ハンドリング用の例外を発生させる。 */
      RAISE OVER_LIMIT20999;

    END IF;

    /*** デバッグログ出力 ***/
    debug_output('e_sindan_del end');

  EXCEPTION

    /* 例外処理済み(ORA-20999)の場合 */
    WHEN OVER_LIMIT20999 THEN

      /* 例外ハンドリング用の例外を発生させる。 */
      RAISE OVER_LIMIT20999;


    /* その他予期せぬエラーの場合 */
    WHEN OTHERS THEN

      /* エラー内容をコンソールに出力する。 */
      DBMS_OUTPUT.PUT_LINE(SQLERRM);

      /* ログ出力内容を編集する。 */
      g_v_log_msg := 'イベント内容[履歴データ削除機能で異常が発生しました。]'
        || 'Oracleエラー番号・Oracleエラーメッセージ['
        || SQLERRM
        || ']補足情報[予期せぬエラー。]';

      /* ログ出力を行う。 */
      log_output(LVL_ERROR, 'LH07004', g_v_log_msg, 'e_sindan_del');

      /* 例外ハンドリング用の例外を発生させる。 */
      RAISE OVER_LIMIT20999;

  END;

  /**
   * 自動劣化判定運転状態削除処理
   */
  PROCEDURE e_auto_ope_del(i_v_ew_flg IN VARCHAR2, i_v_rdata_del_base_date IN VARCHAR2) IS

  /* 自動劣化判定運転状態削除SQL */
  v_sql_e_auto_ope_del VARCHAR2(4096);

  /* 削除件数・コミット済み削除件数の初期値設定 */

  /* 自動劣化判定運転状態削除件数 */
  n_e_auto_ope_del_num NUMBER := 0;

  /* 自動劣化判定運転状態コミット済み削除件数 */
  n_e_auto_ope_cmt_num NUMBER := 0;

  BEGIN

    /*** デバッグログ出力 ***/
    debug_output('e_auto_ope_del start');

    /* 汎用コードマスタから、自動劣化判定運転状態の保有期間を取得する。 */
    hoyu_kikan_sel('004007', '10', '自動劣化判定運転状態', 'e_auto_ope_del');

    /* 自動劣化判定運転状態Ｅｎ削除SQL */
    v_sql_e_auto_ope_del := '
      DELETE
        /*+ INDEX(EAO1 E_AUTO_OPE_P) <ks:rdata_del_pkg_body.sql:del> */
      FROM ' || g_v_ew_schema || '.E_AUTO_OPE EAO1
      WHERE EXISTS (
        SELECT 1
        FROM
          (SELECT
             /*+ INDEX(EAO E_AUTO_OPE_N2) */
             EAO.A_AUTO_OPE_ID
           FROM
             ' || g_v_ew_schema || '.E_AUTO_OPE EAO
           WHERE
             EAO.A_REC_TIMESTAMP < ADD_MONTHS(TO_DATE(' || i_v_rdata_del_base_date || '000000
               , ''YYYYMMDDHH24MISS''), -' || g_n_hoyu_kikan || ')
           AND
             ROWNUM <= '|| g_n_bunkatsu_commit ||'
          ) EAO_ROWNUM
        WHERE
          EAO_ROWNUM.A_AUTO_OPE_ID = EAO1.A_AUTO_OPE_ID
      )
      ';

    debug_output('SQL文（自動劣化判定運転状態Ｅｎ削除）[' || v_sql_e_auto_ope_del || ']');

    /* 自動劣化判定運転状態のＥｎレコードの削除 */
    LOOP

      BEGIN

        /* 自動劣化判定運転状態Ｅｎを削除する。 */
        EXECUTE IMMEDIATE v_sql_e_auto_ope_del;

      EXCEPTION

        /* エラーが発生した場合 */
        WHEN OTHERS THEN

          /* エラー内容をコンソールに出力する。 */
          DBMS_OUTPUT.PUT_LINE(SQLERRM);

          /* ログ出力内容を編集する。 */
          g_v_log_msg := 'イベント内容[履歴データ削除機能で異常が発生しました。]'
            || 'Oracleエラー番号・Oracleエラーメッセージ['
            || SQLERRM
            || ']補足情報[自動劣化判定運転状態Ｅｎの削除でエラー。]';

          /* ログ出力を行う。 */
          log_output(LVL_ERROR, 'LH07004', g_v_log_msg, 'e_auto_ope_del');

          /* 異常発生フラグをONに設定する */
          ERROR_FLG := '1';

          /* ループを抜ける。 */
          EXIT;

      END;

      /* 削除件数を格納する。 */
      n_e_auto_ope_del_num := SQL%ROWCOUNT;

      debug_output('自動劣化判定運転状態Ｅｎのレコード削除件数['
        || n_e_auto_ope_del_num || ']');

      /* 削除件数が0件の場合、ループを抜ける。 */
      EXIT WHEN n_e_auto_ope_del_num = 0;

      BEGIN

        /* コミットを実施する。 */
        COMMIT;

      EXCEPTION

        /* エラーが発生した場合 */
        WHEN OTHERS THEN

          /* エラー内容をコンソールに出力する。 */
          DBMS_OUTPUT.PUT_LINE(SQLERRM);

          /* ログ出力内容を編集する。 */
          g_v_log_msg := 'イベント内容[履歴データ削除機能で異常が発生しました。]'
            || 'Oracleエラー番号・Oracleエラーメッセージ['
            || SQLERRM
            || ']補足情報[コミットでエラー。]';

          /* ログ出力を行う。 */
          log_output(LVL_ERROR, 'LH07004', g_v_log_msg, 'e_auto_ope_del');

          /* 異常発生フラグをONに設定する */
          ERROR_FLG := '1';

          /* ループを抜ける。 */
          EXIT;

      END;

      /* コミット済み削除件数に削除件数を加算する。 */

      /* 自動劣化判定運転状態コミット済み削除件数 */
      n_e_auto_ope_cmt_num
        := n_e_auto_ope_cmt_num + n_e_auto_ope_del_num;

    END LOOP;

    /* ログ出力内容を編集する。 */
    g_v_log_msg := 'イベント内容[自動劣化判定運転状態の削除が終了しました。]'
      || '削除対象Ｅｎ名[自動劣化判定運転状態Ｅｎ]削除レコード数['
      || n_e_auto_ope_cmt_num
      || ']';

    /* ログ出力を行う。 */
    log_output(LVL_INFO, 'LH07003', g_v_log_msg, 'e_auto_ope_del');

    /* 異常発生フラグがONの場合 */
    IF ERROR_FLG = '1' THEN

      /* 例外ハンドリング用の例外を発生させる。 */
      RAISE OVER_LIMIT20999;

    END IF;

    /*** デバッグログ出力 ***/
    debug_output('e_auto_ope_del end');

  EXCEPTION

    /* 例外処理済み(ORA-20999)の場合 */
    WHEN OVER_LIMIT20999 THEN

      /* 例外ハンドリング用の例外を発生させる。 */
      RAISE OVER_LIMIT20999;


    /* その他予期せぬエラーの場合 */
    WHEN OTHERS THEN

      /* エラー内容をコンソールに出力する。 */
      DBMS_OUTPUT.PUT_LINE(SQLERRM);

      /* ログ出力内容を編集する。 */
      g_v_log_msg := 'イベント内容[履歴データ削除機能で異常が発生しました。]'
        || 'Oracleエラー番号・Oracleエラーメッセージ['
        || SQLERRM
        || ']補足情報[予期せぬエラー。]';

      /* ログ出力を行う。 */
      log_output(LVL_ERROR, 'LH07004', g_v_log_msg, 'e_auto_ope_del');

      /* 例外ハンドリング用の例外を発生させる。 */
      RAISE OVER_LIMIT20999;

  END;

  /**
   * 警報マスク履歴削除処理
   */
  PROCEDURE e_keiho_mskr_del(i_v_ew_flg IN VARCHAR2, i_v_rdata_del_base_date IN VARCHAR2) IS

  /* 警報マスク履歴削除SQL */
  v_sql_e_keiho_mskr_del VARCHAR2(4096);

  /* 削除件数・コミット済み削除件数の初期値設定 */

  /* 警報マスク履歴削除件数 */
  n_e_keiho_mskr_del_num NUMBER := 0;

  /* 警報マスク履歴コミット済み削除件数 */
  n_e_keiho_mskr_cmt_num NUMBER := 0;

  BEGIN

    /*** デバッグログ出力 ***/
    debug_output('e_keiho_mskr_del start');

    /* 汎用コードマスタから、警報マスク履歴の保有期間を取得する。 */
    hoyu_kikan_sel('004007', '11', '警報マスク履歴', 'e_keiho_mskr_del');

    /* 警報マスク履歴Ｅｎ削除SQL */
    v_sql_e_keiho_mskr_del := '
      DELETE
        /*+ INDEX(EKMS1 E_KEIHO_MSKR_P) <ks:rdata_del_pkg_body.sql:del> */
      FROM ' || g_v_ew_schema || '.E_KEIHO_MSKR EKMS1
      WHERE EXISTS (
        SELECT 1
        FROM
          (SELECT
             /*+ INDEX(EKMS E_KEIHO_MSKR_N1) */
             EKMS.A_KEIHO_MASK_RID
           FROM
             ' || g_v_ew_schema || '.E_KEIHO_MSKR EKMS
           WHERE
             EKMS.A_SET_KAI_DT < ADD_MONTHS(TO_DATE(' || i_v_rdata_del_base_date || '000000
               , ''YYYYMMDDHH24MISS''), -' || g_n_hoyu_kikan || ')
           AND
             ROWNUM <= '|| g_n_bunkatsu_commit ||'
          ) EKMS_ROWNUM
        WHERE
          EKMS_ROWNUM.A_KEIHO_MASK_RID = EKMS1.A_KEIHO_MASK_RID
      )
      ';

    debug_output('SQL文（警報マスク履歴Ｅｎ削除）[' || v_sql_e_keiho_mskr_del || ']');

    /* 警報マスク履歴のＥｎレコードの削除 */
    LOOP

      BEGIN

        /* 警報マスク履歴Ｅｎを削除する。 */
        EXECUTE IMMEDIATE v_sql_e_keiho_mskr_del;

      EXCEPTION

        /* エラーが発生した場合 */
        WHEN OTHERS THEN

          /* エラー内容をコンソールに出力する。 */
          DBMS_OUTPUT.PUT_LINE(SQLERRM);

          /* ログ出力内容を編集する。 */
          g_v_log_msg := 'イベント内容[履歴データ削除機能で異常が発生しました。]'
            || 'Oracleエラー番号・Oracleエラーメッセージ['
            || SQLERRM
            || ']補足情報[警報マスク履歴Ｅｎの削除でエラー。]';

          /* ログ出力を行う。 */
          log_output(LVL_ERROR, 'LH07004', g_v_log_msg, 'e_keiho_mskr_del');

          /* 異常発生フラグをONに設定する */
          ERROR_FLG := '1';

          /* ループを抜ける。 */
          EXIT;

      END;

      /* 削除件数を格納する。 */
      n_e_keiho_mskr_del_num := SQL%ROWCOUNT;

      debug_output('警報マスク履歴Ｅｎのレコード削除件数[' || n_e_keiho_mskr_del_num || ']');

      /* 削除件数が0件の場合、ループを抜ける。 */
      EXIT WHEN n_e_keiho_mskr_del_num = 0;

      BEGIN

        /* コミットを実施する。 */
        COMMIT;

      EXCEPTION

        /* エラーが発生した場合 */
        WHEN OTHERS THEN

          /* エラー内容をコンソールに出力する。 */
          DBMS_OUTPUT.PUT_LINE(SQLERRM);

          /* ログ出力内容を編集する。 */
          g_v_log_msg := 'イベント内容[履歴データ削除機能で異常が発生しました。]'
            || 'Oracleエラー番号・Oracleエラーメッセージ['
            || SQLERRM
            || ']補足情報[コミットでエラー。]';

          /* ログ出力を行う。 */
          log_output(LVL_ERROR, 'LH07004', g_v_log_msg, 'e_keiho_mskr_del');

          /* 異常発生フラグをONに設定する */
          ERROR_FLG := '1';

          /* ループを抜ける。 */
          EXIT;

      END;

      /* コミット済み削除件数に削除件数を加算する。 */

      /* 警報マスク履歴コミット済み削除件数 */
      n_e_keiho_mskr_cmt_num
        := n_e_keiho_mskr_cmt_num + n_e_keiho_mskr_del_num;

    END LOOP;

    /* ログ出力内容を編集する。 */
    g_v_log_msg := 'イベント内容[警報マスク履歴の削除が終了しました。]'
      || '削除対象Ｅｎ名[警報マスク履歴Ｅｎ]削除レコード数['
      || n_e_keiho_mskr_cmt_num
      || ']';

    /* ログ出力を行う。 */
    log_output(LVL_INFO, 'LH07003', g_v_log_msg, 'e_keiho_mskr_del');

    /* 異常発生フラグがONの場合 */
    IF ERROR_FLG = '1' THEN

      /* 例外ハンドリング用の例外を発生させる。 */
      RAISE OVER_LIMIT20999;

    END IF;

    /*** デバッグログ出力 ***/
    debug_output('e_keiho_mskr_del end');

  EXCEPTION

    /* 例外処理済み(ORA-20999)の場合 */
    WHEN OVER_LIMIT20999 THEN

      /* 例外ハンドリング用の例外を発生させる。 */
      RAISE OVER_LIMIT20999;


    /* その他予期せぬエラーの場合 */
    WHEN OTHERS THEN

      /* エラー内容をコンソールに出力する。 */
      DBMS_OUTPUT.PUT_LINE(SQLERRM);

      /* ログ出力内容を編集する。 */
      g_v_log_msg := 'イベント内容[履歴データ削除機能で異常が発生しました。]'
        || 'Oracleエラー番号・Oracleエラーメッセージ['
        || SQLERRM
        || ']補足情報[予期せぬエラー。]';

      /* ログ出力を行う。 */
      log_output(LVL_ERROR, 'LH07004', g_v_log_msg, 'e_keiho_mskr_del');

      /* 例外ハンドリング用の例外を発生させる。 */
      RAISE OVER_LIMIT20999;

  END;

  /**
   * 履歴データ削除終了処理
   */
  PROCEDURE rdata_del_end IS
  BEGIN

    /*** デバッグログ出力 ***/
    debug_output('rdata_del_end start');

    /* 終了ログの出力 */

    /* データ削除機能終了時のログ出力内容を編集する。 */
    g_v_log_msg := 'イベント内容[履歴データ削除機能が終了しました。]';

    /* ログ出力を行う。 */
    log_output(LVL_INFO, 'LH07002', g_v_log_msg, 'rdata_del_end');

    /*** デバッグログ出力 ***/
    debug_output('rdata_del_end end');

    /* ログファイルをクローズする。 */
    UTL_FILE.FCLOSE(g_log_file);

  EXCEPTION

    /* 予期せぬエラーが発生した場合 */
    WHEN OTHERS THEN

      /* エラー内容をコンソールに出力する。 */
      DBMS_OUTPUT.PUT_LINE(SQLERRM);

      /* ログ出力内容を編集する。 */
      g_v_log_msg := 'イベント内容[履歴データ削除機能で異常が発生しました。]'
        || 'Oracleエラー番号・Oracleエラーメッセージ['
        || SQLERRM
        || ']補足情報[予期せぬエラー。]';

      /* ログ出力を行う。 */
      log_output(LVL_ERROR, 'LH07004', g_v_log_msg, 'rdata_del_end');

      /* 例外ハンドリング用の例外を発生させる。 */
      RAISE OVER_LIMIT20999;

  END;

  /**
   * 保有期間取得処理
   */
  PROCEDURE hoyu_kikan_sel(i_v_multcode_id IN VARCHAR2, i_v_code_prop IN VARCHAR2
    , i_v_group IN VARCHAR2, i_v_proc IN VARCHAR2) IS

  BEGIN

    /*** デバッグログ出力 ***/
    debug_output('hoyu_kikan_sel start');

    BEGIN

      /* 汎用コードマスタより保有期間を取得する。 */
      EXECUTE IMMEDIATE g_v_sql_e_multi_code_sel INTO g_n_hoyu_kikan
        USING i_v_multcode_id, i_v_code_prop;

    EXCEPTION

      /* 取得結果０件の場合 */
      WHEN NO_DATA_FOUND THEN

        /* コンソール出力内容を編集する */
        g_v_csl_msg := 'ORA-20000: 汎用コードマスタからの取得に失敗しました。'
          || '監視システムに問い合わせて下さい。';

        /* エラー内容をコンソールに出力する。 */
        DBMS_OUTPUT.PUT_LINE(g_v_csl_msg);

        /* ログ出力内容を編集する。 */
        g_v_log_msg := 'イベント内容[履歴データ削除機能で異常が発生しました。]'
          || 'Oracleエラー番号・Oracleエラーメッセージ['
          || g_v_csl_msg
          || ']補足情報[汎用コードマスタに'
          || i_v_group
          || 'の保有期間が設定されていません。]';

        /* ログ出力を行う。 */
        log_output(LVL_ERROR, 'LH07004', g_v_log_msg, i_v_proc);

        /* 例外ハンドリング用の例外を発生させる。 */
        RAISE OVER_LIMIT20999;


      /* その他のエラーの場合 */
      WHEN OTHERS THEN

        /* エラー内容をコンソールに出力する。 */
        DBMS_OUTPUT.PUT_LINE(SQLERRM);

        /* ログ出力内容を編集する。 */
        g_v_log_msg := 'イベント内容[履歴データ削除機能で異常が発生しました。]'
          || 'Oracleエラー番号・Oracleエラーメッセージ['
          || SQLERRM
          || ']補足情報[保有期間取得でエラー。]';

        /* ログ出力を行う。 */
        log_output(LVL_ERROR, 'LH07004', g_v_log_msg, i_v_proc);

        /* 例外ハンドリング用の例外を発生させる。 */
        RAISE OVER_LIMIT20999;

    END;

    debug_output('保有期間[' || g_n_hoyu_kikan || ']');

    /* 保有期間のチェック */

    /* 保有期間が１未満である場合 */
    IF g_n_hoyu_kikan < 1 THEN

      /* コンソール出力内容を編集する */
      g_v_csl_msg := 'ORA-20000: 汎用コードマスタからの取得に失敗しました。'
        || '監視システムに問い合わせて下さい。';

      /* エラー内容をコンソールに出力する。 */
      DBMS_OUTPUT.PUT_LINE(g_v_csl_msg);

      /* ログ出力内容を編集する。 */
      g_v_log_msg := 'イベント内容[履歴データ削除機能で異常が発生しました。]'
        || 'Oracleエラー番号・Oracleエラーメッセージ['
        || g_v_csl_msg
        || ']補足情報[汎用コードマスタに設定されている'
        || i_v_group
        || 'の保有期間の値が適切ではありません。'
        || i_v_group
        || 'の保有期間＝'
        || g_n_hoyu_kikan
        || ']';

      /* ログ出力を行う。 */
      log_output(LVL_ERROR, 'LH07004', g_v_log_msg, i_v_proc);

      /* 例外ハンドリング用の例外を発生させる。 */
      RAISE OVER_LIMIT20999;

    END IF;

    /*** デバッグログ出力 ***/
    debug_output('hoyu_kikan_sel end');

  END;

  /**
   * ログ出力処理
   */
  PROCEDURE log_output(i_v_lvl IN VARCHAR2, i_v_msg_id IN VARCHAR2, i_v_msg IN VARCHAR2
    , i_v_proc IN VARCHAR2) IS

  /* ログメッセージ */
  v_log_msg VARCHAR2(32767);

  BEGIN

    /* システム日時を取得する。 */
    EXECUTE IMMEDIATE g_v_sql_sys_date_sel INTO g_v_sys_date;

    /* ログ出力内容を編集する。 */
    v_log_msg := '[' || i_v_lvl || ']|' || g_v_sys_date || '|rdata_del_pkg|' || i_v_msg
      || '(' || i_v_msg_id || ')' || i_v_proc;

    /* ログファイルに出力する。 */
      UTL_FILE.PUT_LINE(g_log_file, v_log_msg);

  END;

  /**
   * デバッグ出力処理
   */
  PROCEDURE debug_output(i_v_msg IN VARCHAR2) IS

  /* ログメッセージ */
  v_log_msg VARCHAR2(32767);

  BEGIN

    IF DEBUG_FLG = 'ON' THEN

      /* システム日時を取得する。 */
      EXECUTE IMMEDIATE g_v_sql_sys_date_sel INTO g_v_sys_date;

      /* ログ出力内容を編集する。 */
      v_log_msg := '[DEBUG]|' || g_v_sys_date || '|rdata_del_pkg|' || i_v_msg;

      /* ログファイルに出力する。 */
      UTL_FILE.PUT_LINE(g_log_file, v_log_msg);

    END IF;

  END;

END rdata_del_pkg;
/