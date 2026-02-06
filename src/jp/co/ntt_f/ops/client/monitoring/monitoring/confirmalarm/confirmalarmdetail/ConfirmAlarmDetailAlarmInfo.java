package jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmdetail;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.SingleSpaceReplace;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.TextHelper;
import jp.co.ntt_f.ops.common.constants.KeihoDtSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.KyoyuFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;
// CWK2-0144 PT2 追加行
import jp.co.ntt_f.ops.common.constants.ShindanStateFlgConstants;
import jp.co.ntt_f.ops.common.constants.SikenFlgConstants;
import jp.co.ntt_f.ops.common.constants.SinsetuFlgConstants;
import jp.co.ntt_f.ops.common.constants.TaiocyuFlgConstants;
import jp.co.ntt_f.ops.common.constants.YokukaiSbtCdConstants;

/**
 * <p>[概 要] 警報確認詳細画面の警報情報保持クラスです。</p>
 * <p>[詳 細] 警報キャッシュから取得した警報確認詳細画面で扱う情報を保持します。</p>
 * <p>[備 考] データアクセサメソッドのみのクラスです。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/25 CWK2-0182 PT  対応。
 *            2006/07/04 CWK2-0195 PT2 対応。
 *            2006/08/24 CWK2-0144 PT2 対応。
 *            2006/12/26 v2_2-15,22,25 変更。
 *            2008/01/29 v3_2-365 変更。</p>
 * <p>Copyright(c) 2005,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 久保 崇
 * @author 2006/07/04 原口 雅則 CWK2-0195 PT2 バグ修正
 * @author 2006/08/24 原口 雅則 CWK2-0144 PT2 バグ修正
 * @author 2006/12/26 李 可 v2_2-15,22,25 変更
 * @author 2008/01/29 方 頴慧 v3_2-365 変更
 */
public final class ConfirmAlarmDetailAlarmInfo {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ConfirmAlarmDetailAlarmInfo.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 発生状況一覧用の警報・端子種別設定です。
     */
    private ConfirmAlarmDetailComAlarmKindInfo comAlarmKindInfo =
        ConfirmAlarmDetailComAlarmKindInfo.getInstance();

    /**
     * 設置フロア名称の文字列長です。
     */
    private static final int LEN_FLOOR_NM = 10;

    /**
     * 設備名称(共有)(監視装置名称(共有))の文字列長です。
     */
    private static final int LEN_SOT_NM1 = 30;

    /**
     * 設備・号器の画面表示用にあける半角スペースの数です。
     */
    private static final int EQUIP_SPACE = 6;

    /**
     * 号器の文字列長です。
     */
    private static final int LEN_GOKI = 4;

    /**
     * 警報種別名称の文字列長です。
     */
    private static final int LEN_KEIHOUSBT_NM = 10;

    /**
     * 警報内容名称の文字列長です。
     */
    private static final int LEN_KEIHOU_NM = 30;

    /**
     * 資産管理会社名称・資産管理会社事業所名称の文字列長です。
     */
    private static final int LEN_SISNKAI_NM = 40;

    // CWK2-0195 PT2 追加開始
    /**
     * 対応分類名称の文字列長です。
     */
    private static final int LEN_TAIOUBUNRUI_NM = 30;
    // CWK2-0195 PT2 追加終了

    /**
     * RE状態(装置試験中フラグ)の画面表示文字列です。
     */
    private static final String TEXT_RESTATE = "試験中";

    /**
     * 警報抑止の画面表示文字列です。
     * 要素の1番目の要素には1行目の表示文字列、2番目は2行目の表示文字列です。
     */
    private static final String[] TEXT_ALARM_DETER = {"警報", "抑止"};

    /**
     * 停電抑止の画面表示文字列です。
     * 要素の1番目の要素には1行目の表示文字列、2番目は2行目の表示文字列です。
     */
    private static final String[] TEXT_POWERFAIL_DETER = {"停電", "抑止"};

    /**
     * 多発抑止の画面表示文字列です。
     * 要素の1番目の要素には1行目の表示文字列、2番目は2行目の表示文字列です。
     */
    private static final String[] TEXT_MANY_DETER = {"多発", "抑止"};

    /**
     * 遠隔試験の画面表示文字列です。
     * 要素の1番目の要素には1行目の表示文字列、2番目は2行目の表示文字列です。
     */
    private static final String[] TEXT_REMOTE_TEST = {"遠隔", "試験"};

    /**
     * 劣化試験の画面表示文字列です。
     * 要素の1番目の要素には1行目の表示文字列、2番目は2行目の表示文字列です。
     */
    private static final String[] TEXT_LOST_TEST = {"劣化", "試験"};

    /**
     * 診断テキストです。
     */
    private static final String TEXT_CHECK = "●";

    /**
     * 設備状態(試験中)テキストです。
     */
    private static final String TEXT_EQUIP_TEST = "試験中";

    /**
     * 設備状態(新設中)テキストです。
     */
    private static final String TEXT_EQUIP_SINSETU = "新設中";

    /**
     * 設備状態(対応中)テキストです。
     */
    private static final String TEXT_EQUIP_SUPPORT = "対応有り";

    /**
     * 診断の「有」状態です。
     */
    private static final String ON_CHECK = "有";

    /**
     * 診断の「無」状態です。
     */
    private static final String OFF_CHECK = "";

    /**
     * 共有フラグが立っている際、警報内容に追記するテキストです。
     */
    private static final String COM_TEXT = "（共有）";

    //v2_2-25 追加開始
    /**
     * 自動配信対象の表示用文字列です。
     */
    private static final String TEXT_JIDOUHAISINTAISYOU = "配信対象";

    /**
     * 診断の「採取中」状態です。
     */
    private static final String DURING = "採取中";

    /**
     * 診断の「他装置診断有」状態です。
     */
    private static final String OTHERHAVE = "他装置有";
    
    //v2_2-25 追加終了

    /**
     * 警報キャッシュ警報情報の発生警報IDです。
     */
    private long genId = NullValueConstants.LONG_NULL;

    /**
     * 警報キャッシュ警報情報の復旧警報IDです。
     */
    private long restId = NullValueConstants.LONG_NULL;

    /**
     * 警報情報のM系・簡易RE識別フラグです。
     */
    private int mbFlg = NullValueConstants.INT_NULL;

    /**
     * 警報キャッシュ警報情報の発生・復旧識別です。
     */
    private int genRestDisting = NullValueConstants.INT_NULL;

    /**
     * 警報キャッシュ警報情報の警報内容CDです。
     */
    private int keihouCd = NullValueConstants.INT_NULL;

    /**
     * 警報キャッシュ警報情報の警報内容名称です。
     */
    private String keihouNm = null;

    /**
     * 警報キャッシュ警報情報の警報種別CDです。
     */
    private int keihousbtCd = NullValueConstants.INT_NULL;

    /**
     * 警報キャッシュ警報情報の警報種別名称です。
     */
    private String keihousbtNm = null;

    /**
     * 警報キャッシュ警報情報の警報識別CDです。
     */
    private int keihoSibtCd = NullValueConstants.INT_NULL;

    /**
     * 警報キャッシュ警報情報の警報識別詳細CDです。
     */
    private int keihoSibtDetailCd = NullValueConstants.INT_NULL;

    /**
     * 警報キャッシュ警報情報の対応分類CDです。
     */
    private int taioubunruiCd = NullValueConstants.INT_NULL;

    /**
     * 警報キャッシュ警報情報の対応分類名称です。
     */
    private String taioubunruiNm = null;

    /**
     * 警報キャッシュ警報情報の共有フラグです。
     */
    private int kyoyuFlg = NullValueConstants.INT_NULL;

    /**
     * 設備I/F種別です。
     */
    private int sotiIfCd = NullValueConstants.INT_NULL;

    /**
     * 警報キャッシュ警報情報の警報発生日時です。
     */
    private Date alarmGenDt = null;

    /**
     * 警報キャッシュ警報情報の確認画面表示フラグ(発生)です。
     */
    private int genConfirmDispFlg = NullValueConstants.INT_NULL;

    /**
     * 警報キャッシュ警報情報の警報日時識別(発生)です。
     */
    private int genKeihoDtSbt = NullValueConstants.INT_NULL;

    /**
     * 警報キャッシュ警報情報の診断グループ識別です。
     */
    private String shindanG = null;

    /**
     * 警報キャッシュ警報情報の警報復旧日時です。
     */
    private Date alarmRestDt = null;

    /**
     * 警報キャッシュ警報情報の確認画面表示フラグ(復旧)です。
     */
    private int restConfirmDispFlg = NullValueConstants.INT_NULL;

    /**
     * 警報キャッシュ警報情報の警報日時識別(復旧)です。
     */
    private int restKeihoDtSbt = NullValueConstants.INT_NULL;

    /**
     * 警報キャッシュ警報情報のRE試験中(装置試験中フラグ)です。
     */
    private int resikenFlg = NullValueConstants.INT_NULL;

    /**
     * 警報キャッシュ警報情報の新設中試験モードフラグです。
     */
    private int sinsetuFlg = NullValueConstants.INT_NULL;

    /**
     * 警報キャッシュ警報情報の対応中フラグです。
     */
    private int taiocyuFlg = NullValueConstants.INT_NULL;

    //v2_2-25 追加開始
    /**
     * 警報キャッシュ警報情報の自動配信対象フラグです。
     */
    private int jidouHaisintsFlg = NullValueConstants.INT_NULL;
    //v2_2-25 追加終了

    /**
     * 警報キャッシュ警報情報の遠隔試験中フラグです。
     */
    private int ensikenFlg = NullValueConstants.INT_NULL;

    /**
     * 警報キャッシュ警報情報の多発警報マスク中フラグです。
     */
    private int manyMaskFlg = NullValueConstants.INT_NULL;

    /**
     * 警報キャッシュ警報情報の最新多発警報マスク中フラグです。
     */
    private int newestManyMaskFlg = NullValueConstants.INT_NULL;

    // CWK2-0144 PT2 追加開始
    /**
     * 診断情報採取状態フラグです。
     */
    private int shindanStateFlg = NullValueConstants.INT_NULL;
    // CWK2-0144 PT2 追加終了

    /**
     * 警報キャッシュ警報情報の設定値識別CD1です。
     */
    private int setteisbtCd1 = NullValueConstants.INT_NULL;

    /**
     * 警報キャッシュ警報情報の時間しきい値1設定値です。
     */
    private int tm1Value = NullValueConstants.INT_NULL;

    /**
     * 警報キャッシュ警報情報の設定値識別CD2です。
     */
    private int setteisbtCd2 = NullValueConstants.INT_NULL;

    /**
     * 警報キャッシュ警報情報の時間しきい値2設定値です。
     */
    private int tm2Value = NullValueConstants.INT_NULL;

    /**
     * 警報キャッシュ警報情報の抑止解除種別CDです。
     */
    private int yokukaiSbtCd = NullValueConstants.INT_NULL;

    /**
     * 警報キャッシュ警報情報の装置試験中フラグです。
     */
    private int sikenFlg = NullValueConstants.INT_NULL;

    /**
     * 警報キャッシュ警報情報の監視装置IDです。
     */
    private String sotId = null;

    /**
     * 警報キャッシュ警報情報の設置フロアCDです。
     */
    private int floorCd = NullValueConstants.INT_NULL;

    /**
     * 警報キャッシュ警報情報の設置フロア名称です。
     */
    private String floorNm = null;

    /**
     * 警報キャッシュ設備状態情報の機器品名CDです。
     */
    private long kikiCd = NullValueConstants.LONG_NULL;

    /**
     * 警報キャッシュ警報情報の監視装置名称(共有)です。
     */
    private String sotNm1 = null;

    /**
     * 警報キャッシュ警報情報の監視装置名称(個別)です。
     */
    private String sotNm2 = null;

    /**
     * 警報キャッシュ警報情報の号器です。
     */
    private int goki = NullValueConstants.INT_NULL;

    /**
     * 警報キャッシュ警報情報のユニット台数(ユニット数)です。
     */
    private int unitSu = NullValueConstants.INT_NULL;

    /**
     * 警報キャッシュ警報情報の監視設備資産管理会社CDです。
     */
    private int sSisnkaiCd = NullValueConstants.INT_NULL;

    /**
     * 警報キャッシュ警報情報の監視設備資産管理会社名称です。
     */
    private String sSisnkaiNm = null;

    /**
     * 警報キャッシュ警報情報の資産管理事業所CDです。
     */
    private int sisnjgshCd = NullValueConstants.INT_NULL;

    /**
     * 警報キャッシュ警報情報の資産管理事業所名称です。
     */
    private String sisnjgshNm = null;

    /**
     * この警報に関連する複数の計測値情報(発生)クラスです。
     */
    private List genMeasValInfoList = null;

    /**
     * この警報に関連する複数の計測値情報(復旧)クラスです。
     */
    private List restMeasValInfoList = null;

    /**
     * 発生計測値リストです。
     */
    private List genMeasValList = new ArrayList();

    /**
     * 復旧計測値リストです。
     */
    private List restMeasValList = new ArrayList();

    /**
     * 端末共通情報を取得します。
     */
    private ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
    // v3_2-365 追加開始
    /**
     * 警報キャッシュ警報情報の装置特異情報フラグです。
     */
    private int sotiTokuiFlg = NullValueConstants.INT_NULL;

    /**
     * 警報キャッシュ警報情報の警報特異情報フラグです。
     */
    private int keihoTokuiFlg = NullValueConstants.INT_NULL;
    // v3_2-365 追加終了
    /**
     * <p>[概 要] 警報確認詳細用の対応分類表示有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @return 警報確認詳細用の対応分類表示有無
     */
    boolean isCustomerFlg() {
        // お客様端末の場合trueを返す。
        return clientInfo.isCustomerUser();
    }

    /**
     * <p>[概 要] 発生警報IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生警報ID
     */
    long getGenId() {
        return this.genId;
    }

    /**
     * <p>[概 要] 発生警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenId 発生警報ID
     */
    void setGenId(long newGenId) {
        this.genId = newGenId;
    }

    /**
     * <p>[概 要] 復旧警報IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 復旧警報ID
     */
    long getRestId() {
        return this.restId;
    }

    /**
     * <p>[概 要] 復旧警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRestId 復旧警報ID
     */
    void setRestId(long newRestId) {
        this.restId = newRestId;
    }

    /**
     * <p>[概 要] M系・簡易RE識別フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return M系・簡易RE識別フラグ
     */
    public int getMbFlg() {
        return mbFlg;
    }

    /**
     * <p>[概 要] M系・簡易RE識別フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMbFlg M系・簡易RE識別フラグ
     */
    public void setMbFlg(int newMbFlg) {
        this.mbFlg = newMbFlg;
    }

    /**
     * <p>[概 要] 発生・復旧識別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生・復旧識別
     */
    public int getGenRestDisting() {
        return this.genRestDisting;
    }

    /**
     * <p>[概 要] 発生・復旧識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenRestDisting 発生・復旧識別
     */
    void setGenRestDisting(int newGenRestDisting) {
        this.genRestDisting = newGenRestDisting;
    }

    /**
     * <p>[概 要] 警報内容CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容CD
     */
    int getKeihouCd() {
        return this.keihouCd;
    }

    /**
     * <p>[概 要] 警報内容CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouCd 警報内容CD
     */
    void setKeihouCd(int newKeihouCd) {
        this.keihouCd = newKeihouCd;
    }

    /**
     * <p>[概 要] 警報内容名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容名称
     */
    public String getKeihouNm() {
        return this.keihouNm;
    }

    /**
     * <p>[概 要] テーブル表示用警報内容名称を取得します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した警報種別名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容名称
     */
    String getTableKeihouNm() {

        if (this.keihouNm == null) {

            // 警報内容名称がnullなら
            // "？"でパディングし、返す
            return StringUtil.rightPadding("",
                                            PaddingCharConstants.DOUBLE_QUEST,
                                            LEN_KEIHOU_NM);
        }
        return this.getKeihouNm();
    }

    /**
     * <p>[概 要] CSV出力用警報内容名称を取得します。</p>
     * <p>[詳 細] CSV出力用に編集した警報内容名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容名称
     */
    String getCsvKeihouNm() {
        return this.getTableKeihouNm();
    }

    /**
     * <p>[概 要] XML出力用警報内容名称を取得します。</p>
     * <p>[詳 細] XML出力用に編集した警報種別名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容名称
     */
    String getXmlKeihouNm() {
        return this.getTableKeihouNm();
    }

    /**
     * <p>[概 要] 警報内容名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouNm 警報内容名称
     */
    void setKeihouNm(String newKeihouNm) {
        this.keihouNm = newKeihouNm;
    }

    /**
     * <p>[概 要] 警報種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別CD
     */
    int getKeihousbtCd() {
        return this.keihousbtCd;
    }

    /**
     * <p>[概 要] 警報種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihousbtCd 警報種別CD
     */
    void setKeihousbtCd(int newKeihousbtCd) {
        this.keihousbtCd = newKeihousbtCd;
    }

    /**
     * <p>[概 要] 警報種別名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別名称
     */
    public String getKeihousbtNm() {
        return this.keihousbtNm;
    }

    /**
     * <p>[概 要] テーブル表示用警報種別名称を取得します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した警報種別名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別名称
     */
    String getTableKeihousbtNm() {

        String tableKeihousbtNm = this.keihousbtNm;
        if (tableKeihousbtNm == null) {
            // 警報種別名称がnullなら
            // "？"でパディングし、返す
            tableKeihousbtNm = StringUtil.rightPadding("",
                                                    PaddingCharConstants.DOUBLE_QUEST,
                                                    LEN_KEIHOUSBT_NM);
        }

        if (this.getKyoyuFlg() == KyoyuFlgConstants.EXIST) {
            // 共有フラグが立っている場合
            // （共有）を警報種別に追加し、半角スペースでパディングし、返す
            tableKeihousbtNm = tableKeihousbtNm + COM_TEXT;
        }

        return tableKeihousbtNm;
    }

    /**
     * <p>[概 要] CSV出力用警報種別名称を取得します。</p>
     * <p>[詳 細] CSV出力用に編集した警報種別名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別名称
     */
    String getCsvKeihousbtNm() {
        return this.getTableKeihousbtNm();
    }

    /**
     * <p>[概 要] XML出力用警報種別名称を取得します。</p>
     * <p>[詳 細] XML出力用に編集した警報種別名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別名称
     */
    String getXmlKeihousbtNm() {
        return this.getTableKeihousbtNm();
    }

    /**
     * <p>[概 要] 警報種別名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihousbtNm 警報種別名称
     */
    void setKeihousbtNm(String newKeihousbtNm) {
        this.keihousbtNm = newKeihousbtNm;
    }

    /**
     * <p>[概 要] 警報識別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別CD
     */
    public int getKeihoSibtCd() {
        return this.keihoSibtCd;
    }

    /**
     * <p>[概 要] 警報識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSibtCd 警報識別CD
     */
    void setKeihoSibtCd(int newKeihoSibtCd) {
        this.keihoSibtCd = newKeihoSibtCd;
    }

    /**
     * <p>[概 要] 警報識別詳細CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別詳細CD
     */
    int getKeihoSistCd() {
        return this.keihoSibtDetailCd;
    }

    /**
     * <p>[概 要] 警報識別詳細CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSibtDetailCd 警報識別詳細CD
     */
    void setKeihoSistCd(int newKeihoSibtDetailCd) {
        this.keihoSibtDetailCd = newKeihoSibtDetailCd;
    }

    /**
     * <p>[概 要] 対応分類CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類CD
     */
    int getTaioubunruiCd() {
        return this.taioubunruiCd;
    }

    /**
     * <p>[概 要] 対応分類CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiCd 対応分類CD
     */
    void setTaioubunruiCd(int newTaioubunruiCd) {
        this.taioubunruiCd = newTaioubunruiCd;
    }

    /**
     * <p>[概 要] 対応分類名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類名称
     */
    String getTaioubunruiNm() {
        return this.taioubunruiNm;
    }

    /**
     * <p>[概 要] テーブル表示用対応分類名称を取得します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した対応分類名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類名称
     */
    String getTableTaioubunruiNm() {

        // CWK2-0195 PT2 修正開始
        //if (this.isCustomerFlg() || this.taioubunruiNm == null) {
        //
        //    // お客様端末の場合、あるいは対応分類名称がnullなら
        //    // "－"を返却する
        //    return PaddingCharConstants.DOUBLE_HYPHEN;
        //}
        //
        //return this.taioubunruiNm;

        // お客様端末の場合 "－" を返却
        if (this.isCustomerFlg()) {
            return PaddingCharConstants.DOUBLE_HYPHEN;
        }
        // 対応分類ＣＤ = null の場合 "－" を返却
        if (this.taioubunruiCd == NullValueConstants.INT_NULL) {
            return PaddingCharConstants.DOUBLE_HYPHEN;
        }
        // 対応分類名称 = null の場合 "？" 変換して返却
        return TextHelper.nullToQuestion(this.taioubunruiNm, LEN_TAIOUBUNRUI_NM);
        // CWK2-0195 PT2 修正終了
    }

    /**
     * <p>[概 要] CSV出力用対応分類名称を取得します。</p>
     * <p>[詳 細] CSV出力用に編集した対応分類名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類名称
     */
    String getCsvTaioubunruiNm() {
        return this.getTableTaioubunruiNm();
    }

    /**
     * <p>[概 要] XML出力用対応分類名称を取得します。</p>
     * <p>[詳 細] XML出力用に編集した対応分類名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類名称
     */
    String getXmlTaioubunruiNm() {
        return this.getTableTaioubunruiNm();
    }

    /**
     * <p>[概 要] 対応分類名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiNm 対応分類名称
     */
    void setTaioubunruiNm(String newTaioubunruiNm) {
            this.taioubunruiNm = newTaioubunruiNm;
    }

    /**
     * <p>[概 要] 共有フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 共有フラグ
     */
    public int getKyoyuFlg() {
        return this.kyoyuFlg;
    }

    /**
     * <p>[概 要] 共有フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKyoyuFlg 共有フラグ
     */
    public void setKyoyuFlg(int newKyoyuFlg) {
        this.kyoyuFlg = newKyoyuFlg;
    }

    /**
     * <p>[概 要] 設備I/F種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備I/F種別
     */
    public int getSotiIfCd() {
        return this.sotiIfCd;
    }

    /**
     * <p>[概 要] 設備I/F種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiIfCd 設備I/F種別
     */
    public void setSotiIfCd(int newSotiIfCd) {
        this.sotiIfCd = newSotiIfCd;
    }

    /**
     * <p>[概 要] 警報発生日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報発生日時
     */
    public Date getAlarmGenDt() {
        return this.alarmGenDt;
    }

    /**
     * <p>[概 要] テーブル表示用警報発生日時を取得します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した警報発生日時を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報発生日時
     */
    String getTableAlarmGenDt() {
        return getEditGenDate(this.alarmGenDt);
    }

    /**
     * <p>[概 要] CSV出力用警報発生日時を取得します。</p>
     * <p>[詳 細] CSV出力用に編集した警報発生日時を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報発生日時
     */
    String getCsvAlarmGenDt() {
        return this.getTableAlarmGenDt();
    }

    /**
     * <p>[概 要] XML出力用警報発生日時を取得します。</p>
     * <p>[詳 細] XML出力用に編集した警報発生日時を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報発生日時
     */
    String getXmlAlarmGenDt() {
        return SingleSpaceReplace.replace(this.getTableAlarmGenDt());
    }

    /**
     * <p>[概 要] 警報発生日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmGenDt 警報発生日時
     */
    void setAlarmGenDt(Date newAlarmGenDt) {
        this.alarmGenDt = newAlarmGenDt;
    }

    /**
     * <p>[概 要] 確認画面表示フラグ(発生)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 確認画面表示フラグ(発生)
     */
    public int getGenConfirmDispFlg() {
        return this.genConfirmDispFlg;
    }

    /**
     * <p>[概 要] 確認画面表示フラグ(発生)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenConfirmDispFlg 確認画面表示フラグ(発生)
     */
    public void setGenConfirmDispFlg(int newGenConfirmDispFlg) {
        this.genConfirmDispFlg = newGenConfirmDispFlg;
    }

    /**
     * <p>[概 要] 警報日時識別(発生)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報日時識別(発生)
     */
    int getGenKeihoDtSbt() {
        return this.genKeihoDtSbt;
    }

    /**
     * <p>[概 要] 警報日時識別(発生)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihodtSbt 警報日時識別(発生)
     */
    void setGenKeihoDtSbt(int newKeihodtSbt) {
        this.genKeihoDtSbt = newKeihodtSbt;
    }

    /**
     * <p>[概 要] 警報復旧日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報復旧日時
     */
    public Date getAlarmRestDt() {
        return this.alarmRestDt;
    }

    /**
     * <p>[概 要] テーブル表示用警報復旧日時を取得します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した警報復旧日時を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報復旧日時
     */
    String getTableAlarmRestDt() {
        return getEditRestDate(this.alarmRestDt);
    }

    /**
     * <p>[概 要] CSV出力用警報復旧日時を取得します。</p>
     * <p>[詳 細] CSV出力用に編集した警報復旧日時を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報復旧日時
     */
    String getCsvAlarmRestDt() {
        return this.getTableAlarmRestDt();
    }

    /**
     * <p>[概 要] XML出力用警報復旧日時を取得します。</p>
     * <p>[詳 細] XML出力用に編集した警報復旧日時を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報復旧日時
     */
    String getXmlAlarmRestDt() {
        return SingleSpaceReplace.replace(this.getTableAlarmRestDt());
    }

    /**
     * <p>[概 要] 警報復旧日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmRestDt 警報復旧日時
     */
    void setAlarmRestDt(Date newAlarmRestDt) {
        this.alarmRestDt = newAlarmRestDt;
    }

    /**
     * <p>[概 要] 確認画面表示フラグ(復旧)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 確認画面表示フラグ(復旧)
     */
    public int getRestConfirmDispFlg() {
        return this.restConfirmDispFlg;
    }

    /**
     * <p>[概 要] 確認画面表示フラグ(復旧)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRestConfirmDispFlg 確認画面表示フラグ(復旧)
     */
    public void setRestConfirmDispFlg(int newRestConfirmDispFlg) {
        this.restConfirmDispFlg = newRestConfirmDispFlg;
    }

    /**
     * <p>[概 要] 警報日時識別(復旧)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報日時識別(復旧)
     */
    public int getRestKeihoDtSbt() {
        return this.restKeihoDtSbt;
    }

    /**
     * <p>[概 要] 警報日時識別(復旧)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRestKeihoDtSbt 警報日時識別(復旧)
     */
    public void setRestKeihoDtSbt(int newRestKeihoDtSbt) {
        this.restKeihoDtSbt = newRestKeihoDtSbt;
    }

    /**
     * <p>[概 要] 診断グループ識別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断グループ識別
     */
    String getShindanG() {
        return this.shindanG;
    }

    /**
     * <p>[概 要] テーブル表示用診断グループ識別を取得します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した診断グループ識別を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断
     */
    String getTableShindanG() {

        // newCheckがnull以外なら、"●"を画面上に表示させる
        // CWK2-0144 PT2 修正開始
        //if (!comAlarmKindInfo.isShindanFlg() && this.shindanG != null) {
        if (!comAlarmKindInfo.isShindanFlg()
                && (this.shindanG != null || this.shindanStateFlg == ShindanStateFlgConstants.DURING)) {
        // CWK2-0144 PT2 修正終了
            return TEXT_CHECK;
        }

        return "";
    }

    /**
     * <p>[概 要] CSV表示用診断グループ識別(発生)を取得します。</p>
     * <p>[詳 細] CSV表示用に編集した診断グループ識別(発生)を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断
     */
    String getCsvShindanG() {

        //v2_2-22 変更開始
        // CWK2-0144 PT2 修正開始
        //if (!comAlarmKindInfo.isShindanFlg() && this.shindanG != null) {
        //if (!comAlarmKindInfo.isShindanFlg()
        //        && (this.shindanG != null || this.shindanStateFlg == ShindanStateFlgConstants.DURING)) {
        // CWK2-0144 PT2 修正終了
        //    return ON_CHECK;
        //}
        if (null != this.shindanG ){
            switch (shindanStateFlg) {
                // 診断情報採取状態フラグ：3
                case ShindanStateFlgConstants.OTHER :
                    return ConfirmAlarmDetailAlarmInfo.OTHERHAVE;
                // 診断情報採取状態フラグ：null
                case NullValueConstants.INT_NULL :
                // 診断情報採取状態フラグ：1
                case ShindanStateFlgConstants.DURING :
                // 診断情報採取状態フラグ：2
                case ShindanStateFlgConstants.FINISHED :
                    return ConfirmAlarmDetailAlarmInfo.ON_CHECK;
                default :
                    break;
                    
            }
        } else if(shindanStateFlg == ShindanStateFlgConstants.DURING){
            // 診断情報採取状態フラグが「採取中」の場合
            
            return ConfirmAlarmDetailAlarmInfo.DURING;
        }
        //v2_2-22 変更終了

        return OFF_CHECK;
    }

    /**
     * <p>[概 要] XML表示用診断グループ識別(発生)を取得します。</p>
     * <p>[詳 細] XML表示用に編集した診断グループ識別(発生)を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断
     */
    String getXmlShindanG() {

        //v2_2-22 変更開始
        // newCheckがnull以外なら、"●"を画面上に表示させる
        // CWK2-0144 PT2 修正開始
        //if (!comAlarmKindInfo.isShindanFlg() && this.shindanG != null) {
        //if (!comAlarmKindInfo.isShindanFlg()
        //        && (this.shindanG != null || this.shindanStateFlg == ShindanStateFlgConstants.DURING)) {
        // CWK2-0144 PT2 修正終了
        //    return TEXT_CHECK;
        //}
        if (null != this.shindanG ){
            switch (shindanStateFlg) {
                // 診断情報採取状態フラグ：3
                case ShindanStateFlgConstants.OTHER :
                    return ConfirmAlarmDetailAlarmInfo.OTHERHAVE;
                // 診断情報採取状態フラグ：null
                case NullValueConstants.INT_NULL :
                // 診断情報採取状態フラグ：1
                case ShindanStateFlgConstants.DURING :
                // 診断情報採取状態フラグ：2
                case ShindanStateFlgConstants.FINISHED :
                    return ConfirmAlarmDetailAlarmInfo.ON_CHECK;
                default :
                    break;
                    
            }
        } else if(shindanStateFlg == ShindanStateFlgConstants.DURING){
            // 診断情報採取状態フラグが「採取中」の場合
            
            return ConfirmAlarmDetailAlarmInfo.DURING;
        }
        //v2_2-22 変更終了

        return PaddingCharConstants.DOUBLE_PADDING_CHAR;
    }

    /**
     * <p>[概 要] 診断グループ識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newShindanG 診断グループ識別
     */
    void setShindanG(String newShindanG) {
        this.shindanG = newShindanG;
    }

    /**
     * <p>[概 要] 試験中(装置試験中フラグ)を取得します。</p>
     * <p>[詳 細] 警報確認詳細画面においてRE状態を表します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験中(装置試験中フラグ)
     */
    public int getResikenFlg() {
        return this.resikenFlg;
    }

    /**
     * <p>[概 要] テーブル表示用試験中(装置試験中フラグ)を取得します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した試験中(警報確認詳細画面においてRE状態)を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return RE状態
     */
    String getTableResikenFlg() {

        // ＲＥ試験中フラグの判定
        if (!comAlarmKindInfo.isReTestingFlg() && this.resikenFlg == SikenFlgConstants.FLAG_ON) {
            // 試験中の場合、"試験中"を返す
            return TEXT_RESTATE;
        }

        // 試験中ではない場合、空文字を返す
        return "";
    }

    /**
     * <p>[概 要] CSV出力用試験中(装置試験中フラグ)を取得します。</p>
     * <p>[詳 細] CSV出力用に編集した試験中(警報確認詳細画面においてRE状態)を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return RE状態
     */
    String getCsvResikenFlg() {
        return this.getTableResikenFlg();
    }

    /**
     * <p>[概 要] XML出力用試験中(装置試験中フラグ)を取得します。</p>
     * <p>[詳 細] XML出力用に編集した試験中(警報確認詳細画面においてRE状態)を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return RE状態
     */
    String getXmlResikenFlg() {

        // 試験中フラグの判定
        if (!comAlarmKindInfo.isReTestingFlg() && this.resikenFlg == SikenFlgConstants.FLAG_ON) {
            // 試験中の場合、"試験中"を返す
            return TEXT_RESTATE;
        }

        return PaddingCharConstants.DOUBLE_PADDING_CHAR;
    }

    /**
     * <p>[概 要] 試験中(装置試験中フラグ)を設定します。</p>
     * <p>[詳 細] 警報確認詳細画面においてRE状態を表します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResikenFlg 試験中(装置試験中フラグ)
     */
    void setResikenFlg(int newResikenFlg) {
        this.resikenFlg = newResikenFlg;
    }

    /**
     * <p>[概 要] 新設中フラグ(新設中試験モードフラグ)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新設中フラグ(新設中試験モードフラグ)
     */
    public int getSinsetuFlg() {
        return this.sinsetuFlg;
    }

    /**
     * <p>[概 要] テーブル表示用新設中フラグ(新設中試験モードフラグ)を取得します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した設備状態(新設中)を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備状態(新設中)
     */
    String getTableSinsetuFlg() {

        if (!this.isCustomerFlg()
                && this.sinsetuFlg == SinsetuFlgConstants.FLAG_ON) {
            // お客様端末ではなく、新設中フラグが新設中の場合
            return "［" + TEXT_EQUIP_SINSETU + "］" + PaddingCharConstants.DOUBLE_PADDING_CHAR;
        }

        // 上記以外は空文字を返す
        return "";
    }

    /**
     * <p>[概 要] CSV出力用新設中フラグ(新設中試験モードフラグ)を取得します。</p>
     * <p>[詳 細] CSV出力用に編集した設備状態(新設中)を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備状態(新設中)
     */
    String getCsvSinsetuFlg() {

        if (!this.isCustomerFlg()
                && this.sinsetuFlg == SinsetuFlgConstants.FLAG_ON) {
            // お客様端末ではなく、新設中フラグが新設中の場合
            return TEXT_EQUIP_SINSETU;
        }

        // 上記以外は空文字を返す
        return "";
    }

    /**
     * <p>[概 要] XML出力用新設中フラグ(新設中試験モードフラグ)を取得します。</p>
     * <p>[詳 細] XML出力用に編集した設備状態(新設中)を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備状態(新設中)
     */
    String getXmlSinsetuFlg() {

        if (!this.isCustomerFlg()
                && this.sinsetuFlg == SinsetuFlgConstants.FLAG_ON) {
            // お客様端末ではなく、新設中フラグが新設中の場合
            return "［" + TEXT_EQUIP_SINSETU + "］" + PaddingCharConstants.DOUBLE_PADDING_CHAR;
        }

        return PaddingCharConstants.DOUBLE_PADDING_CHAR;
    }

    /**
     * <p>[概 要] 新設中フラグ(新設中試験モードフラグ)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSinsetuFlg 新設中フラグ(新設中試験モードフラグ)
     */
    void setSinsetuFlg(int newSinsetuFlg) {
        this.sinsetuFlg = newSinsetuFlg;
    }

    /**
     * <p>[概 要] 対応中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応中フラグ
     */
    int getTaiocyuFlg() {
        return this.taiocyuFlg;
    }

    /**
     * <p>[概 要] テーブル表示用対応中フラグを取得します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した設備状態(対応有り)を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備状態(対応有り)
     */
    String getTableTaiocyuFlg() {

        if (!this.isCustomerFlg()
                && this.taiocyuFlg == TaiocyuFlgConstants.FLG_SUPPORT) {
            // お客様端末ではなく、対応中フラグが対応中の場合
            return "［" + TEXT_EQUIP_SUPPORT + "］";
        }

        // 上記以外は空文字を返す
        return "";
    }

    /**
     * <p>[概 要] CSV出力用対応中フラグを取得します。</p>
     * <p>[詳 細] CSV出力用に編集した設備状態(対応有り)を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備状態(対応有り)
     */
    String getCsvTaiocyuFlg() {

        if (!this.isCustomerFlg()
                && this.taiocyuFlg == TaiocyuFlgConstants.FLG_SUPPORT) {
            // お客様端末ではなく、対応中フラグが対応中の場合
            return TEXT_EQUIP_SUPPORT;
        }

        // 上記以外は空文字を返す
        return "";
    }

    /**
     * <p>[概 要] XML出力用対応中フラグを取得します。</p>
     * <p>[詳 細] XML出力用に編集した設備状態(対応有り)を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備状態(対応有り)
     */
    String getXmlTaiocyuFlg() {

        if (!this.isCustomerFlg()
                && this.taiocyuFlg == TaiocyuFlgConstants.FLG_SUPPORT) {
            // お客様端末ではなく、対応中フラグが対応中の場合
            return "［" + TEXT_EQUIP_SUPPORT + "］";
        }

        // 上記以外は空文字を返す
        return PaddingCharConstants.DOUBLE_PADDING_CHAR;

    }

    /**
     * <p>[概 要] 対応中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiocyuFlg 対応中フラグ
     */
    void setTaiocyuFlg(int newTaiocyuFlg) {
        this.taiocyuFlg = newTaiocyuFlg;
    }

    /**
     * <p>[概 要] 遠隔試験中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔試験中フラグ
     */
    public int getEnsikenFlg() {
        return this.ensikenFlg;
    }

    /**
     * <p>[概 要] 遠隔試験中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEnsikenFlg 遠隔試験中フラグ
     */
    public void setEnsikenFlg(int newEnsikenFlg) {
        this.ensikenFlg = newEnsikenFlg;
    }

    /**
     * <p>[概 要] 多発警報マスク中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 多発警報マスク中フラグ
     */
    public int getManyMaskFlg() {
        return this.manyMaskFlg;
    }

    /**
     * <p>[概 要] 多発警報マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newManyMaskFlg 多発警報マスク中フラグ
     */
    public void setManyMaskFlg(int newManyMaskFlg) {
        this.manyMaskFlg = newManyMaskFlg;
    }

    /**
     * <p>[概 要] 最新多発警報マスク中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新多発警報マスク中フラグ
     */
    public int getNewestManyMaskFlg() {
        return this.newestManyMaskFlg;
    }

    /**
     * <p>[概 要] 最新多発警報マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestManyMaskFlg 最新多発警報マスク中フラグ
     */
    public void setNewestManyMaskFlg(int newNewestManyMaskFlg) {
        this.newestManyMaskFlg = newNewestManyMaskFlg;
    }

    /**
     * <p>[概 要] 診断情報採取状態フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0144 PT2 対応により追加。</p>
     * @return 診断情報採取状態フラグ
     */
    public int getShindanStateFlg() {
        return this.shindanStateFlg;
    }

    /**
     * <p>[概 要] 診断情報採取状態フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0144 PT2 対応により追加。</p>
     * @param newShindanStateFlg 診断情報採取状態フラグ
     */
    public void setShindanStateFlg(int newShindanStateFlg) {
        this.shindanStateFlg = newShindanStateFlg;
    }

    /**
     * <p>[概 要] 設定値識別CD1を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定値識別CD1
     */
    public int getSetteisbtCd1() {
        return this.setteisbtCd1;
    }

    /**
     * <p>[概 要] 設定値識別CD1を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetteisbtCd1 設定値識別CD1
     */
    public void setSetteisbtCd1(int newSetteisbtCd1) {
        this.setteisbtCd1 = newSetteisbtCd1;
    }

    /**
     * <p>[概 要] 時間しきい値1設定値を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値1設定値
     */
    public int getTm1Value() {
        return this.tm1Value;
    }

    /**
     * <p>[概 要] 時間しきい値1設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm1Value 時間しきい値1設定値
     */
    public void setTm1Value(int newTm1Value) {
        this.tm1Value = newTm1Value;
    }

    /**
     * <p>[概 要] 設定値識別CD2を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定値識別CD2
     */
    public int getSetteisbtCd2() {
        return this.setteisbtCd2;
    }

    /**
     * <p>[概 要] 設定値識別CD2を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetteisbtCd2 設定値識別CD2
     */
    public void setSetteisbtCd2(int newSetteisbtCd2) {
        this.setteisbtCd2 = newSetteisbtCd2;
    }

    /**
     * <p>[概 要] 時間しきい値2設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値2設定値
     */
    public int getTm2Value() {
        return this.tm2Value;
    }

    /**
     * <p>[概 要] 時間しきい値2設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm2Value 時間しきい値2設定値
     */
    public void setTm2Value(int newTm2Value) {
        this.tm2Value = newTm2Value;
    }

    /**
     * <p>[概 要] 抑止解除種別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 抑止解除種別CD
     */
    int getYokukaiSbtCd() {
        return this.yokukaiSbtCd;
    }

    /**
     * <p>[概 要] テーブルの1行目表示用抑止解除種別名称を取得します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した抑止解除種別名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 1行目解除情報文字列
     */
    String getTableFirstYokukaiNm() {
        // 抑止解除種別CD判定処理
        switch (getYokukaiSbtCd()) {
            case YokukaiSbtCdConstants.ALARM_DETER:
                // 警報抑止の場合
                // 1行目警報抑止表示文字列を返す
                return TEXT_ALARM_DETER[0];

            case YokukaiSbtCdConstants.POWERFAIL_DETER:
                // 停電抑止の場合
                // 1行目停電抑止表示文字列を返す
                return TEXT_POWERFAIL_DETER[0];

            case YokukaiSbtCdConstants.MANY_DETER:
                // 多発抑止の場合
                // 1行目多発抑止表示文字列を返す
                return TEXT_MANY_DETER[0];

            case YokukaiSbtCdConstants.REMOTE_TEST:
                // 遠隔試験抑止の場合
                // 1行目遠隔試験表示文字列を返す
                return TEXT_REMOTE_TEST[0];

            case YokukaiSbtCdConstants.LOST_TEST:
                // 劣化試験の場合
                // 1行目劣化試験表示文字列を返す
                return TEXT_LOST_TEST[0];

            default:
                // 上記以外の場合、breakし、メソッドリターンで空文字を返す
                break;
        }

        return "";
    }

    /**
     * <p>[概 要] XML出力用抑止解除種別名称を取得します。</p>
     * <p>[詳 細] XML出力用に編集した抑止解除種別名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 1行目解除情報文字列
     */
    String getXmlFirstYokukaiNm() {
        // 抑止解除種別CD判定処理
        switch (getYokukaiSbtCd()) {
            case YokukaiSbtCdConstants.NON_SETUP:
                // 未設定の場合
                return PaddingCharConstants.DOUBLE_PADDING_CHAR;

            case YokukaiSbtCdConstants.ALARM_DETER:
                // 警報抑止の場合
                // 1行目警報抑止表示文字列を返す
                return TEXT_ALARM_DETER[0];

            case YokukaiSbtCdConstants.POWERFAIL_DETER:
                // 停電抑止の場合
                // 1行目停電抑止表示文字列を返す
                return TEXT_POWERFAIL_DETER[0];

            case YokukaiSbtCdConstants.MANY_DETER:
                // 多発抑止の場合
                // 1行目多発抑止表示文字列を返す
                return TEXT_MANY_DETER[0];

            case YokukaiSbtCdConstants.REMOTE_TEST:
                // 遠隔試験抑止の場合
                // 1行目遠隔試験表示文字列を返す
                return TEXT_REMOTE_TEST[0];

            case YokukaiSbtCdConstants.LOST_TEST:
                // 劣化試験の場合
                // 1行目劣化試験表示文字列を返す
                return TEXT_LOST_TEST[0];

            default:
                // 上記以外の場合、breakし、メソッドリターンで空文字を返す
                break;
        }

        return PaddingCharConstants.DOUBLE_PADDING_CHAR;
    }

    /**
     * <p>[概 要] テーブル2行目表示用抑止解除種別名称を取得します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した抑止解除種別名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 1行目解除情報文字列
     */
    String getTableSecondYokukaiNm() {
        // 抑止解除種別CD判定処理
        switch (getYokukaiSbtCd()) {
            case YokukaiSbtCdConstants.NON_SETUP:
                // 未設定の場合
                return "";

            case YokukaiSbtCdConstants.ALARM_DETER:
                // 警報抑止の場合
                // 2行目警報抑止表示文字列を返す
                return TEXT_ALARM_DETER[1];

            case YokukaiSbtCdConstants.POWERFAIL_DETER:
                // 停電抑止の場合
                // 2行目停電抑止表示文字列を返す
                return TEXT_POWERFAIL_DETER[1];

            case YokukaiSbtCdConstants.MANY_DETER:
                // 多発抑止の場合
                // 2行目多発抑止表示文字列を返す
                return TEXT_MANY_DETER[1];

            case YokukaiSbtCdConstants.REMOTE_TEST:
                // 遠隔試験抑止の場合
                // 2行目遠隔試験表示文字列を返す
                return TEXT_REMOTE_TEST[1];

            case YokukaiSbtCdConstants.LOST_TEST:
                // 劣化試験の場合
                // 2行目劣化試験表示文字列を返す
                return TEXT_LOST_TEST[1];

            default:
                // 上記以外の場合、breakし、メソッドリターンで空文字を返す
                break;
        }

        return "";
    }

    /**
     * <p>[概 要] XML出力用抑止解除種別名称を取得します。</p>
     * <p>[詳 細] XML出力用に編集した抑止解除種別名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 2行目解除情報文字列
     */
    String getXmlSecondYokukaiNm() {
        // 抑止解除種別CD判定処理
        switch (getYokukaiSbtCd()) {
            case YokukaiSbtCdConstants.NON_SETUP:
                // 未設定の場合
                return PaddingCharConstants.DOUBLE_PADDING_CHAR;

            case YokukaiSbtCdConstants.ALARM_DETER:
                // 警報抑止の場合
                // 2行目警報抑止表示文字列を返す
                return TEXT_ALARM_DETER[1];

            case YokukaiSbtCdConstants.POWERFAIL_DETER:
                // 停電抑止の場合
                // 2行目停電抑止表示文字列を返す
                return TEXT_POWERFAIL_DETER[1];

            case YokukaiSbtCdConstants.MANY_DETER:
                // 多発抑止の場合
                // 2行目多発抑止表示文字列を返す
                return TEXT_MANY_DETER[1];

            case YokukaiSbtCdConstants.REMOTE_TEST:
                // 遠隔試験抑止の場合
                // 2行目遠隔試験表示文字列を返す
                return TEXT_REMOTE_TEST[1];

            case YokukaiSbtCdConstants.LOST_TEST:
                // 劣化試験の場合
                // 2行目劣化試験表示文字列を返す
                return TEXT_LOST_TEST[1];

            default:
                // 上記以外の場合、breakし、メソッドリターンで空文字を返す
                break;
        }

        return PaddingCharConstants.DOUBLE_PADDING_CHAR;
    }

   /**
    * <p>[概 要] CSV出力用抑止解除種別名称を取得します。</p>
    * <p>[詳 細] CSV出力用に編集した抑止解除種別名称を返します。</p>
    * <p>[備 考] 特にありません。</p>
    * @return CSV出力用解除情報文字列
    */
   String getCsvYokukaiNm() {
       return this.getTableFirstYokukaiNm() + getTableSecondYokukaiNm();
   }

    /**
     * <p>[概 要] 抑止解除種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYokukaiSbtCd 抑止解除種別CD
     */
    void setYokukaiSbtCd(int newYokukaiSbtCd) {
        this.yokukaiSbtCd = newYokukaiSbtCd;
    }

    /**
     * <p>[概 要] 装置試験中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置試験中フラグ
     */
    public int getSikenFlg() {
        return this.sikenFlg;
    }

    /**
     * <p>[概 要] テーブル表示用装置試験中フラグを取得します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した設備状態(試験中)を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備状態(試験中)
     */
    String getTableSikenFlg() {

        if (!comAlarmKindInfo.isSikenFlg() && this.sikenFlg == SikenFlgConstants.FLAG_ON) {
            // 装置試験中フラグが試験中の場合
            // "試験中"を返す
            return "［" + TEXT_EQUIP_TEST + "］" + PaddingCharConstants.DOUBLE_PADDING_CHAR;
        }

        // 上記以外は空文字を返す
        return "";
    }

    /**
     * <p>[概 要] CSV出力用装置試験中フラグを取得します。</p>
     * <p>[詳 細] CSV出力用に編集した設備状態(試験中)を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備状態(試験中)
     */
    String getCsvSikenFlg() {

        if (!comAlarmKindInfo.isSikenFlg() && this.sikenFlg == SikenFlgConstants.FLAG_ON) {
            // 装置試験中フラグが試験中の場合
            // "試験中"を返す
            return TEXT_EQUIP_TEST;
        }

        // 上記以外は空文字を返す
        return "";
    }

    /**
     * <p>[概 要] XML出力用装置試験中フラグを取得します。</p>
     * <p>[詳 細] XML出力用に編集した設備状態(試験中)を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備状態(試験中)
     */
    String getXmlSikenFlg() {

        if (!comAlarmKindInfo.isSikenFlg() && this.sikenFlg == SikenFlgConstants.FLAG_ON) {
            // 装置試験中フラグが試験中の場合
            // "試験中"を返す
            return "［" + TEXT_EQUIP_TEST + "］" + PaddingCharConstants.DOUBLE_PADDING_CHAR;
        }

        return PaddingCharConstants.DOUBLE_PADDING_CHAR;
    }

    /**
     * <p>[概 要] 装置試験中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSikenFlg 装置試験中フラグ
     */
    void setSikenFlg(int newSikenFlg) {
        this.sikenFlg = newSikenFlg;
    }

    /**
     * <p>[概 要] 監視装置IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID
     */
    String getSotiId() {
        return this.sotId;
    }

    /**
     * <p>[概 要] 監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotId 監視装置ID
     */
    void setSotiId(String newSotId) {
        this.sotId = newSotId;
    }

    /**
     * <p>[概 要] 設置フロアCDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロアCD
     */
    int getFloorCd() {
        return this.floorCd;
    }

    /**
     * <p>[概 要] 設置フロアCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorCd 設置フロアCD
     */
    void setFloorCd(int newFloorCd) {
        this.floorCd = newFloorCd;
    }

    /**
     * <p>[概 要] 設置フロア名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロア名称
     */
    public String getFloorNm() {
        return this.floorNm;
    }

    /**
     * <p>[概 要] テーブル表示用設置フロア名称を取得します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集したフロア名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロア名称
     */
    String getTableFloorNm() {
        if (this.floorNm == null) {
            // フロア名称がnullの場合
            // "？"でパディングし、返す
            return StringUtil.rightPadding("",
                                            PaddingCharConstants.DOUBLE_QUEST,
                                            LEN_FLOOR_NM);
        }

        // 半角スペースでパディングし、返す
        return this.floorNm;
    }

    /**
     * <p>[概 要] CSV出力用設置フロア名称を取得します。</p>
     * <p>[詳 細] CSV出力用に編集したフロア名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロア名称
     */
    String getCsvFloorNm() {
        return this.getTableFloorNm();
    }

    /**
     * <p>[概 要] XML出力用設置フロア名称を取得します。</p>
     * <p>[詳 細] XML出力用に編集したフロア名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロア名称
     */
    String getXmlFloorNm() {
        return this.getTableFloorNm();
    }

    /**
     * <p>[概 要] 設置フロア名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorNm 設置フロア名称
     */
    void setFloorNm(String newFloorNm) {
        this.floorNm = newFloorNm;
    }

    /**
     * <p>[概 要] 機器品名CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機器品名CD
     */
    long getKikiCd() {
        return this.kikiCd;
    }

    /**
     * <p>[概 要] 機器品名CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKikiCd 機器品名CD
     */
    void setKikiCd(long newKikiCd) {
        this.kikiCd = newKikiCd;
    }

    /**
     * <p>[概 要] 設備名称(共有)(監視装置名称(共有))を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備名称(共有)(監視装置名称(共有))
     */
    public String getSotNm1() {
        return this.sotNm1;
    }

    /**
     * <p>[概 要] テーブル表示用設備名称(共有)(監視装置名称(共有))を取得します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した設備名称(共有)を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備名称(共有)(監視装置名称(共有))
     */
    String getTableSotNm1() {

        if (this.sotNm1 == null) {
            // 設備名称(共有)がnullなら
            // "？"でパディングし、返す
            return StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, LEN_SOT_NM1)
                  + StringUtil.rightPadding("", PaddingCharConstants.PADDING_CHAR, EQUIP_SPACE);
        }

        // 半角スペースでパディングし、返す
        return StringUtil.rightPadding(this.sotNm1, PaddingCharConstants.PADDING_CHAR, LEN_SOT_NM1 + EQUIP_SPACE);
    }

    /**
     * <p>[概 要] CSV出力用設備名称(共有)(監視装置名称(共有))を取得します。</p>
     * <p>[詳 細] CSV出力用に編集した設備名称(共有)を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備名称(共有)(監視装置名称(共有))
     */
    String getCsvSotNm1() {
        return this.getSotNm1();
    }

    /**
     * <p>[概 要] XML出力用設備名称(共有)(監視装置名称(共有))を取得します。</p>
     * <p>[詳 細] XML出力用に編集した設備名称(共有)を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備名称(共有)(監視装置名称(共有))
     */
    String getXmlSotNm1() {
        return SingleSpaceReplace.replace(this.getTableSotNm1());
    }

    /**
     * <p>[概 要] 設備名称(共有)(監視装置名称(共有))を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotNm1 設備名称(共有)(監視装置名称(共有))
     */
    void setSotNm1(Object newSotNm1) {
        this.sotNm1 = (String) newSotNm1;
    }

    /**
     * <p>[概 要] 設備名称(個別)(監視装置名称(個別))を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備名称(個別)(監視装置名称(個別))
     */
    public String getSotNm2() {
        return this.sotNm2;
    }

    /**
     * <p>[概 要] テーブル表示用設備名称(個別)(監視装置名称(個別))を取得します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した設備名称(個別)を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備名称(個別)(監視装置名称(個別))
     */
    String getTableSotNm2() {

        if (this.sotNm2 == null) {
            // 設備名称(共有)がnullなら"－"を返却する
            return PaddingCharConstants.DOUBLE_HYPHEN;
        }

        return this.sotNm2;
    }

    /**
     * <p>[概 要] CSV出力用設備名称(個別)(監視装置名称(個別))を取得します。</p>
     * <p>[詳 細] CSV出力用に編集した設備名称(個別)を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備名称(個別)(監視装置名称(個別))
     */
    String getCsvSotNm2() {
        return this.getTableSotNm2();
    }

    /**
     * <p>[概 要] XML出力用設備名称(個別)(監視装置名称(個別))を取得します。</p>
     * <p>[詳 細] XML出力用に編集した設備名称(個別)を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備名称(個別)(監視装置名称(個別))
     */
    String getXmlSotNm2() {
        return this.getTableSotNm2();
    }

    /**
     * <p>[概 要] 設備名称(個別)(監視装置名称(個別))を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotNm2 設備名称(個別)(監視装置名称(個別))
     */
    void setSotNm2(Object newSotNm2) {
        this.sotNm2 = (String) newSotNm2;
    }

    /**
     * <p>[概 要] 号器を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 号器
     */
    public int getGoki() {
        return this.goki;
    }

    /**
     * <p>[概 要] テーブル表示用号器を取得します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した号器を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 号器
     */
    String getTableGoki() {

        if (this.goki == NullValueConstants.INT_NULL) {
            // 号器がnullなら
            // "?"パディングし、返す
            return StringUtil.leftPadding("",
                                           PaddingCharConstants.SINGLE_QUEST,
                                           LEN_GOKI);
        }

        // 半角スペースでパディングし、返す
        return StringUtil.leftPadding(String.valueOf(this.goki),
                                       PaddingCharConstants.PADDING_CHAR,
                                       LEN_GOKI);
    }

    /**
     * <p>[概 要] CSV出力用号器を取得します。</p>
     * <p>[詳 細] CSV出力用に編集した号器を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 号器
     */
    String getCsvGoki() {
        return String.valueOf(this.getGoki());
    }

    /**
     * <p>[概 要] XML出力用号器を取得します。</p>
     * <p>[詳 細] XML出力用に編集した号器を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 号器
     */
    String getXmlGoki() {
        return SingleSpaceReplace.replace(this.getTableGoki());
    }

    /**
     * <p>[概 要] 号器を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGoki 号器
     */
    void setGoki(int newGoki) {
        this.goki = newGoki;
    }

    /**
     * <p>[概 要] ユニット台数(ユニット数)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユニット台数(ユニット数)
     */
    public int getUnitSu() {
        return this.unitSu;
    }

    /**
     * <p>[概 要] CSV出力用ユニット台数を取得します。</p>
     * <p>[詳 細] CSV出力用に編集したユニット台数を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユニット台数(ユニット数)
     */
    String getCsvUnitSu() {

        // ユニット数が論理null値だった場合
        if (this.unitSu == NullValueConstants.INT_NULL) {
            return "";
        }
        return String.valueOf(unitSu);
    }

    /**
     * <p>[概 要] XML出力用ユニット台数を取得します。</p>
     * <p>[詳 細] XML出力用に編集したユニット台数を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユニット台数(ユニット数)
     */
    String getXmlUnitSu() {

        // ユニット数が論理null値だった場合
        if (this.unitSu == NullValueConstants.INT_NULL) {
            return PaddingCharConstants.DOUBLE_PADDING_CHAR;
        }
        return String.valueOf(unitSu);
    }

    /**
     * <p>[概 要] ユニット台数(ユニット数)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUnitSu ユニット台数(ユニット数)
     */
    void setUnitSu(int newUnitSu) {
        this.unitSu = newUnitSu;
    }

    /**
     * <p>[概 要] 監視設備資産管理会社CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視設備資産管理会社CD
     */
    public int getSSisnkaiCd() {
        return this.sSisnkaiCd;
    }

    /**
     * <p>[概 要] 監視設備資産管理会社CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiCd 監視設備資産管理会社CD
     */
    public void setSSisnkaiCd(int newSisnkaiCd) {
        this.sSisnkaiCd = newSisnkaiCd;
    }

    /**
     * <p>[概 要] 資産管理会社名称(監視設備資産管理会社名称)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社名称(監視設備資産管理会社名称)
     */
    public String getSSisnkaiNm() {
        return this.sSisnkaiNm;
    }

    /**
     * <p>[概 要] テーブル表示用資産管理会社名称(監視設備資産管理会社名称)を取得します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した資産管理会社名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備資産管理会社名称
     */
    String getTableSSisnkaiNm() {
        if (this.sSisnkaiNm == null) {
            // 資産管理会社名称がnullなら
            // "？"でパディングし、返す
            return StringUtil.rightPadding("",
                                            PaddingCharConstants.DOUBLE_QUEST,
                                            LEN_SISNKAI_NM);
        }

        // 半角スペースでパディングし、返す
        return this.sSisnkaiNm;
    }

    /**
     * <p>[概 要] CSV出力用資産管理会社名称(監視設備資産管理会社名称)を取得します。</p>
     * <p>[詳 細] CSV出力用に編集した資産管理会社名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社名称(監視設備資産管理会社名称)
     */
    String getCsvSSisnkaiNm() {
        return this.getTableSSisnkaiNm();
    }

    /**
     * <p>[概 要] XML出力用資産管理会社名称(監視設備資産管理会社名称)を取得します。</p>
     * <p>[詳 細] XML出力用に編集した資産管理会社名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備資産管理会社名称
     */
    String getXmlSSisnkaiNm() {
        return this.getTableSSisnkaiNm();
    }

    /**
     * <p>[概 要] 資産管理会社名称(監視設備資産管理会社名称)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSSisnkaiNm 資産管理会社名称(監視設備資産管理会社名称)
     */
    void setSSisnkaiNm(Object newSSisnkaiNm) {
        this.sSisnkaiNm = (String) newSSisnkaiNm;
    }

    /**
     * <p>[概 要] 資産管理事業所CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所CD
     */
    public int getSisnjgshCd() {
        return this.sisnjgshCd;
    }

    /**
     * <p>[概 要] 資産管理事業所CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgshCd 資産管理事業所CD
     */
    public void setSisnjgshCd(int newSisnjgshCd) {
        this.sisnjgshCd = newSisnjgshCd;
    }

    /**
     * <p>[概 要] 資産管理事業所名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所名称
     */
    public String getSisnjgshNm() {
        return this.sisnjgshNm;
    }

    /**
     * <p>[概 要] ツールチップ出力用資産管理事業所名称を取得します。</p>
     * <p>[詳 細] ツールチップ出力用に編集した資産管理事業所名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所名称
     */
    String getTooltipSisnjgshNm() {
        if (this.sisnjgshNm == null) {
            // 資産管理事業所名称がnullなら
            // "？"でパディングし、返す
            return StringUtil.rightPadding("",
                                            PaddingCharConstants.DOUBLE_QUEST,
                                            LEN_SISNKAI_NM);
        }

        // 半角スペースでパディングし、返す
        return StringUtil.rightPadding(this.sisnjgshNm,
                                        PaddingCharConstants.PADDING_CHAR,
                                        LEN_SISNKAI_NM);
    }

    /**
     * <p>[概 要] CSV出力用資産管理事業所名称を取得します。</p>
     * <p>[詳 細] CSV出力用に編集した資産管理事業所名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所名称
     */
    String getCsvSisnjgshNm() {
        return this.getSisnjgshNm();
    }

    /**
     * <p>[概 要] XML出力用資産管理事業所名称を取得します。</p>
     * <p>[詳 細] XML出力用に編集した資産管理事業所名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return XML出力用に編集した資産管理事業所名称
     */
    String getXmlSisnjgshNm() {
        return this.getTooltipSisnjgshNm();
    }

    /**
     * <p>[概 要] 資産管理事業所名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgshNm 資産管理事業所名称
     */
    void setSisnjgshNm(Object newSisnjgshNm) {
        this.sisnjgshNm = (String) newSisnjgshNm;
    }

    /**
     * <p>[概 要] 計測値情報保持クラス(発生)のリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 複数の計測値情報保持クラス(発生)を保持するリスト
     */
    public List getGenMeasValInfoList() {
        return this.genMeasValInfoList;
    }

    /**
     * <p>[概 要] 計測値情報保持クラス(発生)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenMeasValInfoList 計測値情報保持クラス(発生)
     */
    void setGenMeasValInfoList(List newGenMeasValInfoList) {

        if (newGenMeasValInfoList != null && newGenMeasValInfoList.size() != 0) {
            // nullでなく、かつ0個でない場合、それ以外は初期値のまま
            this.genMeasValInfoList = newGenMeasValInfoList;
        }
    }

    /**
     * <p>[概 要] 計測値情報保持クラス(復旧)のリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 複数の計測値情報保持クラス(復旧)を保持するリスト
     */
    public List getRestMeasValInfoList() {
        return this.restMeasValInfoList;
    }

    /**
     * <p>[概 要] 計測値情報保持クラス(復旧)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRestMeasValInfoList 計測値情報保持クラス(復旧)
     */
    void setRestMeasValInfoList(List newRestMeasValInfoList) {

        if (newRestMeasValInfoList != null && newRestMeasValInfoList.size() != 0) {
            // null、かつ0でない場合、それ以外は初期値のまま
            this.restMeasValInfoList = newRestMeasValInfoList;
        }
    }

    /**
     * <p>[概 要] 発生計測値リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生計測値リスト
     */
    public List getGenMeasValList() {
        return this.genMeasValList;
    }

    /**
     * <p>[概 要] 発生計測値リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenMeasValList 発生計測値リスト
     */
    void setGenMeasValList(List newGenMeasValList) {
        this.genMeasValList = newGenMeasValList;
    }

    /**
     * <p>[概 要] 復旧計測値リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 復旧計測値リスト
     */
    public List getRestMeasValList() {
        return this.restMeasValList;
    }

    /**
     * <p>[概 要] 復旧計測値リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRestMeasValList 復旧計測値リスト
     */
    void setRestMeasValList(List newRestMeasValList) {
        this.restMeasValList = newRestMeasValList;
    }

    /**
     * <p>[概 要] 発生警報日時を表示用に編集した文字列を返します。</p>
     * <p>[詳 細] 発生または復旧警報日時の表示用文字列を取得する場合に呼び出されます。</p>
     * <p>[備 考] 引数の文字列は"yyyy/MM/dd HH:mm:ss"でなければいけません。</p>
     * @param dateString 日付文字列
     * @return 表示用に編集した日付文字列(MM/dd HH:mmの形式または(MM/dd HH:mm))
     */
    private String getEditGenDate(Date dateString) {

        if (dateString != null) {
            // 画面表示用日付けフォーマット設定
            //v2_2-15 変更行
            // 表示用に編集した日付文字列(MM/dd HH:mm:ssの形式)
            //StringBuffer sb = new StringBuffer(TextHelper.formatDate(dateString));
            StringBuffer sb = new StringBuffer(TextHelper.formatDate2(dateString));

            // 警報日時識別(発生)の判定
            if (getGenKeihoDtSbt() == KeihoDtSbtFlgConstants.INIT_INFO) {
                // 初期情報の場合
                // ()で括る
                sb.insert(0, "(").append(")");
            }
            return sb.toString();
        }
        return "";
    }

    /**
     * <p>[概 要] 復旧警報日時を表示用に編集した文字列を返します。</p>
     * <p>[詳 細] 復旧警報日時の表示用文字列を取得する場合に呼び出されます。</p>
     * <p>[備 考] 引数の文字列は"yyyy/MM/dd HH:mm:ss"でなければいけません。</p>
     * @param dateString 日付文字列
     * @return 表示用に編集した日付文字列(MM/dd HH:mmの形式または(MM/dd HH:mm))
     */
    private String getEditRestDate(Date dateString) {

        if (dateString != null) {
            // 画面表示用日付けフォーマット設定
            //v2_2-15 変更行
            // 表示用に編集した日付文字列(MM/dd HH:mm:ssの形式)
            //StringBuffer sb = new StringBuffer(TextHelper.formatDate(dateString));
            StringBuffer sb = new StringBuffer(TextHelper.formatDate2(dateString));

            // 警報日時識別(復旧)の判定
            if (getRestKeihoDtSbt() == KeihoDtSbtFlgConstants.INIT_INFO) {
                // 初期情報の場合
                // ()で括る
                sb.insert(0, "(").append(")");
            }
            return sb.toString();
        }
        return "";
    }

    /**             
     * <p>[概 要] テーブル表示用対応分類を取得します。</p>              
     * <p>[詳 細] 画面上のテーブル表示用に警報キャッシュの「自動配信対象フラグ」は１のとき(配信対象)を返します。</p>                
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-25 追加。</p>
     * @return 自動配信対象(配信対象)               
     */             
    String getTableJidouHaisinFlg() {                
        if (!this.isCustomerFlg()               
                && this.jidouHaisintsFlg == TaiocyuFlgConstants.FLG_SUPPORT) {             
            // お客様端末ではなく、自動配信対象フラグが１の場合             
            return "［" + TEXT_JIDOUHAISINTAISYOU + "］";               
        }               

        // 上記以外は空文字を返す              
        return "";              
    }   
    /** 
     * <p>[概 要] CSV出力用対応分類を取得します。</p>   
     * <p>[詳 細] CSV出力用に編集した警報キャッシュの「自動配信対象フラグ」は１のとき(配信対象)を返します。</p> 
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-25 追加。</p>
     * @return 自動配信対象(配信対象)   
     */ 
    String getCsvJidouHaisinFlg() {

        if (!this.isCustomerFlg()
                && this.jidouHaisintsFlg == TaiocyuFlgConstants.FLG_SUPPORT) {
            // お客様端末ではなく、自動配信対象フラグが１の場合
            return TEXT_JIDOUHAISINTAISYOU;
        }

        // 上記以外は空文字を返す
        return "";
    }   

    /** 
     * <p>[概 要] XML出力用対応中フラグを取得します。</p>
     * <p>[詳 細] XML出力用に編集した警報キャッシュの「自動配信対象フラグ」は１のとき(配信対象)を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-25 追加。</p>
     * @return 自動配信対象(配信対象)
     */ 
    String getXmlJidouHaisinFlg() {  

        if (!this.isCustomerFlg()
                && this.jidouHaisintsFlg == TaiocyuFlgConstants.FLG_SUPPORT) { 
            // お客様端末ではなく、自動配信対象フラグが１の場合 
            return "［" + TEXT_JIDOUHAISINTAISYOU + "］";   
        }

        // 上記以外は空文字を返す
        return PaddingCharConstants.DOUBLE_PADDING_CHAR;

    }

    /**
     * <p>[概 要] 自動配信対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-25 追加。</p>
     * @return 自動配信対象フラグ
     */
    public int getJidouHaisintsFlg() {
        return jidouHaisintsFlg;
    }

    /**
     * <p>[概 要] 自動配信対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-25 追加。</p>
     * @param newJidouHaisintyFlg 自動配信対象フラグ
     */
    public void setJidouHaisintsFlg(int newJidouHaisintyFlg) {
        jidouHaisintsFlg = newJidouHaisintyFlg;
    }
    // v3_2-365 追加開始
    /**
     * <p>[概 要] 装置特異情報フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v3_2-365 追加。</p>
     * @return 装置特異情報フラグ
     */
    public int getSotiTokuiFlg() {
        return sotiTokuiFlg;
    }

    /**
     * <p>[概 要] 装置特異情報フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v3_2-365 追加。</p>
     * @param newSotiTokuiFlg 装置特異情報フラグ
     */
    public void setSotiTokuiFlg(int newSotiTokuiFlg) {
        sotiTokuiFlg = newSotiTokuiFlg;
    }

    /**
     * <p>[概 要] 警報特異情報フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v3_2-365 追加。</p>
     * @return 警報特異情報フラグ
     */
    public int getKeihoTokuiFlg() {
        return keihoTokuiFlg;
    }

    /**
     * <p>[概 要] 警報特異情報フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v3_2-365 追加。</p>
     * @param newKeihoTokuiFlg 警報特異情報フラグ
     */
    public void setKeihoTokuiFlg(int newKeihoTokuiFlg) {
        keihoTokuiFlg = newKeihoTokuiFlg;
    }
    // v3_2-365 追加終了
    /**
     * <p>[概 要] オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        // 発生警報ID
        sb.append("genId = ");
        sb.append(this.genId);
        // 復旧警報ID
        sb.append(", restId = ");
        sb.append(this.restId);
        // M系・簡易RE識別フラグ
        sb.append(", mbFlg = ");
        sb.append(this.mbFlg);
        // 発生・復旧識別
        sb.append(", genRestDisting = ");
        sb.append(this.genRestDisting);
        // 警報内容CD
        sb.append(", keihouCd = ");
        sb.append(this.keihouCd);
        // 警報内容名称
        sb.append(", keihouNm = ");
        sb.append(this.keihouNm);
        // 警報種別CD
        sb.append(", keihousbtCd = ");
        sb.append(this.keihousbtCd);
        // 警報種別名称
        sb.append(", keihousbtNm = ");
        sb.append(this.keihousbtNm);
        // 警報識別CD
        sb.append(", keihoSibtCd = ");
        sb.append(this.keihoSibtCd);
        // 警報識別詳細CD
        sb.append(", keihoSibtDetailCd = ");
        sb.append(this.keihoSibtDetailCd);
        // 対応分類CD
        sb.append(", taioubunruiCd = ");
        sb.append(this.taioubunruiCd);
        // 対応分類名称
        sb.append(", taioubunruiNm = ");
        sb.append(this.taioubunruiNm);
        // 共有フラグ
        sb.append(", kyoyuFlg = ");
        sb.append(this.kyoyuFlg);
        // 設備I/F種別
        sb.append(", sotiIfCd = ");
        sb.append(this.sotiIfCd);
        // 警報発生日時
        sb.append(", kGenDt = ");
        sb.append(this.alarmGenDt);
        // 確認画面表示フラグ（発生）
        sb.append(", genConfirmDispFlg = ");
        sb.append(this.genConfirmDispFlg);
        // 警報日時識別(発生)
        sb.append(", genKeihoDtSbt = ");
        sb.append(this.genKeihoDtSbt);
        // 診断グループ識別
        sb.append(", shindanG = ");
        sb.append(this.shindanG);
        // 警報復旧日時
        sb.append(", kRestDt = ");
        sb.append(this.alarmRestDt);
        // 確認画面表示フラグ（復旧）
        sb.append(", restConfirmDispFlg = ");
        sb.append(this.restConfirmDispFlg);
        // 警報日時識別(復旧)
        sb.append(", restKeihoDtSbt = ");
        sb.append(this.restKeihoDtSbt);
        // RE試験中フラグ
        sb.append(", reSikenFlg = ");
        sb.append(this.resikenFlg);
        // 新設試験中モードフラグ
        sb.append(", sinsetuFlg = ");
        sb.append(this.sinsetuFlg);
        // 対応中フラグ
        sb.append(", taiocyuFlg = ");
        sb.append(this.taiocyuFlg);
        //v2_2-25 追加開始
        // 自動配信対象フラグ
        sb.append(", jidouHaisintyFlg = ");
        sb.append(this.jidouHaisintsFlg);
        //v2_2-25 追加終了
        // 遠隔試験中フラグ
        sb.append(", ensikenFlg = ");
        sb.append(this.ensikenFlg);
        // 多発警報マスクフラグ
        sb.append(", manyMaskFlg = ");
        sb.append(this.manyMaskFlg);
        // 最新多発警報マスクフラグ
        sb.append(", newestManyMaskFlg = ");
        sb.append(this.newestManyMaskFlg);
        // CWK2-0144 PT2 追加開始
        // 診断情報採取状態フラグ
        sb.append(", shindanStateFlg = ");
        sb.append(this.shindanStateFlg);
        // CWK2-0144 PT2 追加終了
        // 設定値識別CD1
        sb.append(", setteisbtCd1 = ");
        sb.append(this.setteisbtCd1);
        // 時間しきい値1
        sb.append(", tm1Value = ");
        sb.append(this.tm1Value);
        // 設定値識別CD2
        sb.append(", setteisbtCd2 = ");
        sb.append(this.setteisbtCd2);
        // 時間しきい値2
        sb.append(", tm2Value = ");
        sb.append(this.tm2Value);
        // 抑止解除種別CD
        sb.append(", yokukaiSbtCd = ");
        sb.append(this.yokukaiSbtCd);
        // 装置試験中フラグ
        sb.append(", sikenFlg = ");
        sb.append(this.sikenFlg);
        // 監視装置ID
        sb.append(", sotId = ");
        sb.append(this.sotId);
        // 設置フロアCD
        sb.append(", floorCd = ");
        sb.append(this.floorCd);
        // 設置フロア名称
        sb.append(", floorNm = ");
        sb.append(this.floorNm);
        // 機器品名CD
        sb.append(", kikiCd = ");
        sb.append(this.kikiCd);
        // 監視装置名称(共有)
        sb.append(", sotNm1 = ");
        sb.append(this.sotNm1);
        // 監視装置名称(個別)
        sb.append(", sotNm2 = ");
        sb.append(this.sotNm2);
        // 号器
        sb.append(", goki = ");
        sb.append(this.goki);
        // ユニット数
        sb.append(", unitSu = ");
        sb.append(this.unitSu);
        // 監視設備資産管理会社CD
        sb.append(", sSisnkaiCd = ");
        sb.append(this.sSisnkaiCd);
        // 監視設備資産管理会社名称
        sb.append(", sSisnkaiNm = ");
        sb.append(this.sSisnkaiNm);
        // 資産管理事業所CD
        sb.append(", sisnjgshCd = ");
        sb.append(this.sisnjgshCd);
        // 資産管理事業所名称
        sb.append(", sisnjgshNm = ");
        sb.append(this.sisnjgshNm);
        // v3_2-365 追加開始
        // 装置特異情報フラグ
        sb.append(", sotiTokuiFlg = ");
        sb.append(this.sotiTokuiFlg);
        // 警報特異情報フラグ
        sb.append(", keihoTokuiFlg = ");
        sb.append(this.keihoTokuiFlg);
        // v3_2-365 追加終了

        // 計測値情報(発生)
        if (this.genMeasValInfoList != null) {
            sb.append(", genMeasValInfoList = {");
            for (int i = 0; i < this.genMeasValInfoList.size(); i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = ");
                sb.append("{");
                sb.append(this.genMeasValInfoList.get(i).toString());
                sb.append("}");
            }
        }
        // 計測値情報(復旧)
        if (this.restMeasValInfoList != null) {
            sb.append(", restMeasValInfoList = {");
            for (int i = 0; i < this.restMeasValInfoList.size(); i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = ");
                sb.append("{");
                sb.append(this.restMeasValInfoList.get(i).toString());
                sb.append("}");
            }
        }

        // 発生計測値リスト
        sb.append(", genMeasValList = {");
        int size = genMeasValList.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append("{");
            sb.append(genMeasValList.get(i).toString());
            sb.append("}");
        }
        sb.append("}");

        // 復旧計測値リスト
        sb.append(", restMeasValList = {");
        size = restMeasValList.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append("{");
            sb.append(restMeasValList.get(i).toString());
            sb.append("}");
        }
        sb.append("}");

        return sb.toString();
    }
}

/*
 * $Log: ConfirmAlarmDetailAlarmInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
