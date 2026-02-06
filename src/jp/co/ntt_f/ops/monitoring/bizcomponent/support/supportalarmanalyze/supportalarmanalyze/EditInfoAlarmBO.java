package jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.supportalarmanalyze;

import java.sql.Timestamp;
import java.util.ArrayList;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.eis.node.group.MeasValAlarmInfoBO;

/**
 * <p>[概 要] アラーム情報ビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[履 歴] 2005/11/30 CWK2-0234PT 対応。
 *            2006/05/09 CWK2-0018SP 対応。
 *            2006/05/09 CWK2-0171SI4 対応。
 *            2006/06/05 CWK2-0030PT2 対応。
 *            2006/06/28 CWK2-0161SP,CWK2-0115PT2 対応。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 邊 煕福 初版
 * @author 2006/05/09 藤本 勇人 CWK2-0018SP,CWK2-0171SI4 対応
 * @author 2006/06/05 内海 淳 CWK2-0030PT2 対応
 * @author 2006/06/28 藤本 勇人 CWK2-0161SP,CWK2-0115PT2 対応
 */
public class EditInfoAlarmBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EditInfoAlarmBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

//CWK2-0018SP 削除開始
//    /**
//     * 対応基本IDです。
//     */
//    private String taiouId = null;
//
//    /**
//     * 時計情報です。
//     */
//    private Timestamp time = null;
//
//    /**
//     * 敷地CDです。
//     */
//    private String sikitiCd = null;
//
//    /**
//     * 警報情報数です。
//     */
//    private String alarmInfoNum = null;
//
//    /**
//     * 電文種別です。
//     */
//    private String syubetu1 = null;
//
//    /**
//     * 発生・復旧フラグです。
//     */
//    private String heHuFlg = null;
//
//    /**
//     * 地気ＩＤです。
//     */
//    private String chikiId = null;
//
//    /**
//     * 計測ＩＤです。
//     */
//    private String keisokuId = null;
//
//    /**
//     * 警報内容ＣＤ（計測内容ＣＤ）です。
//     */
//    private String keihouCd = null;
//
//    /**
//     * 警報内容名称（計測内容名称）です。
//     */
//    private String keihouNm = null;
//
//    /**
//     * 警報種別ＣＤです。
//     */
//    private String keihousbtCd = null;
//
//    /**
//     * 警報種別名称です。
//     */
//    private String keihousbtNm = null;
//
//    /**
//     * 警報日時識別です。
//     */
//    private String keihodtSbt = null;
//
//    /**
//     * 警報識別ＣＤです。
//     */
//    private String keihoSibtCd = null;
//
//    /**
//     * 警報識別詳細ＣＤです。
//     */
//    private String keihoSistCd = null;
//
//    /**
//     * 地気端子種別ＣＤです。
//     */
//    private String tikitansisbtCd = null;
//
//    /**
//     * 対応分類ＣＤです。
//     */
//    private String taioubunruiCd = null;
//
//    /**
//     * 対応分類名称です。
//     */
//    private String taioubunruiNm = null;
//
//    /**
//     * 停電マスクフラグです。
//     */
//    private String tidenmskFlg = null;
//
//    /**
//     * 警報マスクフラグです。
//     */
//    private String keihoMskFlg = null;
//
//    /**
//     * 自動配信対象フラグです。
//     */
//    private String autoDelivFlg = null;
//
//    /**
//     * 自動対応管理フラグです。
//     */
//    private String autoTaioFlg = null;
//
//    /**
//     * マクロ警報対象フラグです。
//     */
//    private String macroFlg = null;
//
//    /**
//     * Ｍ系・簡易ＲＥ識別フラグです。
//     */
//    private String mbFlg = null;
//
//    /**
//     * 時間しきい値１設定値です。
//     */
//    private String tm1Value = null;
//
//    /**
//     * 時間しきい値２設定値です。
//     */
//    private String tm2Value = null;
//
//    /**
//     * 時間しきい値設定値識別ＣＤです。
//     */
//    private String timeThrhldSetupDistingCd = null;
//
//    /**
//     * 処理結果です。
//     */
//    private String procSvre = null;
//
//    /**
//     * エラーコードです。
//     */
//    private String errCd = null;
//
//    /**
//     * センタ接続装置ＩＤです。
//     */
//    private String centerDivId = null;
//
//    /**
//     * 情報転送装置ＩＤです。
//     */
//    private String xferId = null;
//
//    /**
//     * ビルＩＤです。
//     */
//    private String billId = null;
//
//    /**
//     * ビル履歴ＩＤです。
//     */
//    private String billRid = null;
//
//    /**
//     * ビルランクＣＤです。
//     */
//    private String blbankCd = null;
//
//    /**
//     * 資産管理会社履歴ＩＤ（ビル）です。
//     */
//    private String sisnkaiBkRid = null;
//
//    /**
//     * 監視装置ＩＤです。
//     */
//    private String sotiId = null;
//
//    /**
//     * 監視装置履歴ＩＤです。
//     */
//    private String ksouchiRid = null;
//
//    /**
//     * ブロック支店ＣＤです。
//     */
//    private String sitenCd = null;
//
//    /**
//     * ブロック支店履歴ＩＤです。
//     */
//    private String sitenRid = null;
//
//    /**
//     * 県域支店ＣＤです。
//     */
//    private String eigyoCd = null;
//
//    /**
//     * 県域支店履歴ＩＤです。
//     */
//    private String eigyoRid = null;
//
//    /**
//     * サービスセンタＣＤです。
//     */
//    private String scCd = null;
//
//    /**
//     * サービスセンタ履歴ＩＤです。
//     */
//    private String scRid = null;
//
//    /**
//     * 設置フロアＣＤです。
//     */
//    private String floorCd = null;
//
//    /**
//     * 設置フロア名称です。
//     */
//    private String floorNm = null;
//
//    /**
//     * 資産管理会社ＣＤ（装置）です。
//     */
//    private String sisnkaiSoCd = null;
//
//    /**
//     * 資産管理会社履歴ＩＤ（装置）です。
//     */
//    private String sisnkaiSoRid = null;
//
//    /**
//     * 資産管理事業本部ＣＤです。
//     */
//    private String sisnjghbCd = null;
//
//    /**
//     * 資産管理事業部ＣＤです。
//     */
//    private String sisnjgbuCd = null;
//
//    /**
//     * 資産管理事業所ＣＤです。
//     */
//    private String sisnjgshCd = null;
//
//    /**
//     * 資産管理事業所履歴ＩＤです。
//     */
//    private String sisnjgshRid = null;
//
//    /**
//     * 新設中試験モードフラグです。
//     */
//    private String sinsetuFlg = null;
//
//    /**
//     * ユニット数です。
//     */
//    private String unitSu = null;
//
//    /**
//     * 計測端子種別ＣＤです。
//     */
//    private String keisokutansisbtCd = null;
//
//    /**
//     * 計測単位ＣＤです。
//     */
//    private String keisokutaniCd = null;
//
//    /**
//     * 計測単位名称です。
//     */
//    private String keisokutaniNm = null;
//
//    /**
//     * 極性です。
//     */
//    private String kyokusei = null;
//
//    /**
//     * 計測値です。
//     */
//    private String keisoku = null;
//
//    /**
//     * 計測値エラーコードです。
//     */
//    private String keisokuErrCd = null;
//
//    /**
//     * 設定値識別ＣＤです。
//     */
//    private String setteisbtCd = null;
//
//    /**
//     * しきい値設定値です。
//     */
//    private String sikiValue = null;
//
//    /**
//     * 警報ＩＤです。
//     */
//    private String macroKeihoId = null;
//
//    /**
//     * 発生中警報ＩＤです。
//     */
//    private long hAKeihoId = NullValueConstants.LONG_NULL;
//
//    /**
//     * 発生・復旧フラグ（チェック後）です。
//     */
//    private String genRestFlgHchkAfter = null;
//
//    /**
//     * 停電マスク中フラグです。
//     */
//    private String tidenmskcFlg = null;
//
//    /**
//     * 警報マスク中フラグです。
//     */
//    private String keihoMskcFlg = null;
//
//    /**
//     * Ｂ系マスク中フラグです。
//     */
//    private String bkeiFlg = null;
//
//    /**
//     * ＲＥ試験中フラグです。
//     */
//    private String resikenFlg = null;
//
//    /**
//     * 装置試験中フラグです。
//     */
//    private String sikenFlg = null; //手元
//
//    /**
//     * 遠隔試験中フラグです。
//     */
//    private String ensikenFlg = null;
//
//    /**
//     * 通信異常マスク中フラグです。
//     */
//    private String tushincFlg = null;
//
//    /**
//     * 放電マスク中フラグです。
//     */
//    private String houdenFlg = null;
//
//    /**
//     * 未確認画面表示フラグです。
//     */
//    private String miKakugamenFlg = null;
//
//    /**
//     * 対応中フラグです。
//     */
//    private String taiocyuflg = null;
//
//    /**
//     * 抑止解除種別ＣＤです。
//     */
//    private String yokukaisbtCd = null;
//
//    /**
//     * 抑止解除日時です。
//     */
//    private String yokusikaijoTime = null;
//
//    /**
//     * 共有フラグです。
//     */
//    private String kyoyuFlg = null;
//
//    /**
//     * 診断グループ識別です。
//     */
//    private String shindanG = null;
//
//    /**
//     * 警報計測値グループＩＤです。
//     */
//    private String keisokuGid = null;
//
//    /**
//     * 計測情報数です。
//     */
//    private String kesokuInfoNum = null;
//
//    /**
//     * 監視装置ＩＤ（計測値）です。
//     */
//    private String sotiIdKeisoku = null;
//
//    /**
//     * 計測内容ＣＤです。
//     */
//    private String keisokuCd = null;
//
//    /**
//     * 計測内容名称です。
//     */
//    private String keisokuNm2 = null;
//
//    /**
//     * 計測端子種別ＣＤです。
//     */
//    private String keisokutansisbtCd2 = null;
//
//    /**
//     * 極性です。
//     */
//    private String kyokusei2 = null;
//
//    /**
//     * 計測値です。
//     */
//    private String keisoku2 = null;
//
//    /**
//     * 計測値エラーコードです。
//     */
//    private String keisokuErrCd2 = null;
//
//    /**
//     * 設定値識別ＣＤです。
//     */
//    private String setteisbtCd2 = null;
//
//    /**
//     * しきい値設定値です。
//     */
//    private String sikiValue2 = null;
//
//    /**
//     * SNMP判定値です。
//     */
//    private boolean snmpFlg = false;
//
//    /**
//     * 計測情報(リスト)です。
//     */
//    private ArrayList listKeisoku = new ArrayList();
//
//CWK2-0018SP 削除終了


//  CWK2-0018SP 追加開始
    /**
     * 対応基本IDです。
     */
    private long taiouId = NullValueConstants.LONG_NULL;

    /**
     * 時計情報です。
     */
    private Timestamp time = null;

//    /**
//     * 敷地CDです。
//     */
//    private String sikitiCd = null;

//    /**
//     * 警報情報数です。
//     */
//    private String alarmInfoNum = null;

//    /**
//     * 電文種別です。
//     */
//    private String syubetu1 = null;

    /**
     * 発生・復旧フラグです。
     */
    private int heHuFlg = NullValueConstants.INT_NULL;

    /**
     * 地気ＩＤです。
     */
    private String chikiId = null;

    /**
     * 計測ＩＤです。
     */
    private String keisokuId = null;

    /**
     * 警報内容ＣＤ（計測内容ＣＤ）です。
     */
    private int keihouCd = NullValueConstants.INT_NULL;

    /**
     * 警報内容名称（計測内容名称）です。
     */
    private String keihouNm = null;

    /**
     * 警報種別ＣＤです。
     */
    private int keihousbtCd = NullValueConstants.INT_NULL;

    /**
     * 警報種別名称です。
     */
    private String keihousbtNm = null;

    /**
     * 警報日時識別です。
     */
    private int keihodtSbt = NullValueConstants.INT_NULL;

    /**
     * 警報識別ＣＤです。
     */
    private int keihoSibtCd = NullValueConstants.INT_NULL;

    /**
     * 警報識別詳細ＣＤです。
     */
    private int keihoSistCd = NullValueConstants.INT_NULL;

    /**
     * 地気端子種別ＣＤです。
     */
    private int tikitansisbtCd = NullValueConstants.INT_NULL;

    /**
     * 対応分類ＣＤです。
     */
    private int taioubunruiCd = NullValueConstants.INT_NULL;

    /**
     * 対応分類名称です。
     */
    private String taioubunruiNm = null;

    /**
     * 停電マスクフラグです。
     */
    private int tidenmskFlg = NullValueConstants.INT_NULL;

    /**
     * 警報マスクフラグです。
     */
    private int keihoMskFlg = NullValueConstants.INT_NULL;

    /**
     * 自動配信対象フラグです。
     */
    private int autoDelivFlg = NullValueConstants.INT_NULL;

    /**
     * 自動対応管理フラグです。
     */
    private int autoTaioFlg = NullValueConstants.INT_NULL;

    /**
     * マクロ警報対象フラグです。
     */
    private int macroFlg = NullValueConstants.INT_NULL;

    /**
     * Ｍ系・簡易ＲＥ識別フラグです。
     */
    private int mbFlg = NullValueConstants.INT_NULL;

    /**
     * 時間しきい値１設定値です。
     */
    private int tm1Value = NullValueConstants.INT_NULL;

    /**
     * 時間しきい値２設定値です。
     */
    private int tm2Value = NullValueConstants.INT_NULL;

//    /**
//     * 時間しきい値設定値識別ＣＤです。
//     */
//    private String timeThrhldSetupDistingCd = null;

    /**
     * 処理結果です。
     */
    private int procSvre = NullValueConstants.INT_NULL;

    /**
     * エラーコードです。
     */
    private int errCd = NullValueConstants.INT_NULL;

    /**
     * センタ接続装置ＩＤです。
     */
    private String centerDivId = null;

    /**
     * 情報転送装置ＩＤです。
     */
    private String xferId = null;

    /**
     * ビルＩＤです。
     */
    private String billId = null;

    /**
     * ビル履歴ＩＤです。
     */
    private long billRid = NullValueConstants.LONG_NULL;

    /**
     * ビルランクＣＤです。
     */
    private int blbankCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理会社履歴ＩＤ（ビル）です。
     */
    private long sisnkaiBkRid = NullValueConstants.LONG_NULL;

    /**
     * 監視装置ＩＤです。
     */
    private String sotiId = null;

    /**
     * 監視装置履歴ＩＤです。
     */
    private long ksouchiRid = NullValueConstants.LONG_NULL;

    /**
     * ブロック支店ＣＤです。
     */
    private int sitenCd = NullValueConstants.INT_NULL;

    /**
     * ブロック支店履歴ＩＤです。
     */
    private long sitenRid = NullValueConstants.LONG_NULL;

    /**
     * 県域支店ＣＤです。
     */
    private int eigyoCd = NullValueConstants.INT_NULL;

    /**
     * 県域支店履歴ＩＤです。
     */
    private long eigyoRid = NullValueConstants.LONG_NULL;

    /**
     * サービスセンタＣＤです。
     */
    private int scCd = NullValueConstants.INT_NULL;

    /**
     * サービスセンタ履歴ＩＤです。
     */
    private long scRid = NullValueConstants.LONG_NULL;

    /**
     * 設置フロアＣＤです。
     */
    private int floorCd = NullValueConstants.INT_NULL;

    /**
     * 設置フロア名称です。
     */
    private String floorNm = null;

    /**
     * 資産管理会社ＣＤ（装置）です。
     */
    private int sisnkaiSoCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理会社履歴ＩＤ（装置）です。
     */
    private long sisnkaiSoRid = NullValueConstants.LONG_NULL;

    /**
     * 資産管理事業本部ＣＤです。
     */
    private int sisnjghbCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理事業部ＣＤです。
     */
    private int sisnjgbuCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理事業所ＣＤです。
     */
    private int sisnjgshCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理事業所履歴ＩＤです。
     */
    private long sisnjgshRid = NullValueConstants.LONG_NULL;

    /**
     * 新設中試験モードフラグです。
     */
    private int sinsetuFlg = NullValueConstants.INT_NULL;

    /**
     * ユニット数です。
     */
    private int unitSu = NullValueConstants.INT_NULL;

    /**
     * 計測端子種別ＣＤです。
     */
    private int keisokutansisbtCd = NullValueConstants.INT_NULL;

    /**
     * 計測単位ＣＤです。
     */
    private int keisokutaniCd = NullValueConstants.INT_NULL;

    /**
     * 計測単位名称です。
     */
    private String keisokutaniNm = null;

    /**
     * 極性です。
     */
    private String kyokusei = null;

    /**
     * 計測値です。
     */
    private String keisoku = null;

    /**
     * 計測値エラーコードです。
     */
    private int keisokuErrCd = NullValueConstants.INT_NULL;

    /**
     * 設定値識別ＣＤです。
     */
    private int setteisbtCd = NullValueConstants.INT_NULL;

    /**
     * しきい値設定値です。
     */
    private String sikiValue = null;

    /**
     * 警報ＩＤです。
     */
    private long keihoId = NullValueConstants.INT_NULL;

    /**
     * 発生中警報ＩＤです。
     */
    private long hAKeihoId = NullValueConstants.LONG_NULL;

    /**
     * 発生・復旧フラグ（チェック後）です。
     */
    private int genRestFlgHchkAfter = NullValueConstants.INT_NULL;

    /**
     * 停電マスク中フラグです。
     */
    private int tidenmskcFlg = NullValueConstants.INT_NULL;

    /**
     * 警報マスク中フラグです。
     */
    private int keihoMskcFlg = NullValueConstants.INT_NULL;

    /**
     * Ｂ系マスク中フラグです。
     */
    private int bkeiFlg = NullValueConstants.INT_NULL;

    /**
     * ＲＥ試験中フラグです。
     */
    private int resikenFlg = NullValueConstants.INT_NULL;

    /**
     * 装置試験中フラグです。
     */
    private int sikenFlg = NullValueConstants.INT_NULL; //手元

    /**
     * 遠隔試験中フラグです。
     */
    private int ensikenFlg = NullValueConstants.INT_NULL;

    /**
     * 通信異常マスク中フラグです。
     */
    private int tushincFlg = NullValueConstants.INT_NULL;

    /**
     * 放電マスク中フラグです。
     */
    private int houdenFlg = NullValueConstants.INT_NULL;

//    /**
//     * 未確認画面表示フラグです。
//     */
//    private int miKakugamenFlg = NullValueConstants.INT_NULL;

//    /**
//     * 対応中フラグです。
//     */
//    private String taiocyuflg = null;

//    /**
//     * 抑止解除種別ＣＤです。
//     */
//    private String yokukaisbtCd = null;

//    /**
//     * 抑止解除日時です。
//     */
//    private String yokusikaijoTime = null;

    /**
     * 共有フラグです。
     */
    private int kyoyuFlg = NullValueConstants.INT_NULL;

//    /**
//     * 診断グループ識別です。
//     */
//    private String shindanG = null;

//  CWK2-0115PT2 修正開始
    /**
     * 警報計測値グループＩＤです。
     */
    private long keisokuGid = NullValueConstants.LONG_NULL;
//  CWK2-0115PT2 修正終了

//    /**
//     * 計測情報数です。
//     */
//    private String kesokuInfoNum = null;

    /**
     * 監視装置ＩＤ（計測値）です。
     */
    private String sotiIdKeisoku = null;

//    /**
//     * 計測内容ＣＤです。
//     */
//    private String keisokuCd = null;

//    /**
//     * 計測内容名称です。
//     */
//    private String keisokuNm2 = null;

//    /**
//     * 計測端子種別ＣＤです。
//     */
//    private String keisokutansisbtCd2 = null;

//    /**
//     * 極性です。
//     */
//    private String kyokusei2 = null;

//    /**
//     * 計測値です。
//     */
//    private String keisoku2 = null;

//    /**
//     * 計測値エラーコードです。
//     */
//    private String keisokuErrCd2 = null;

//    /**
//     * 設定値識別ＣＤです。
//     */
//    private String setteisbtCd2 = null;

//    /**
//     * しきい値設定値です。
//     */
//    private String sikiValue2 = null;

    /**
     * SNMP判定値です。
     */
    private boolean snmpFlg = false;

    /**
     * 計測情報(リスト)です。
     */
    private ArrayList listKeisoku = new ArrayList();

    /**
     * 対応優先ＣＤです。
     */
    private int taiouYusenCd = NullValueConstants.INT_NULL;

    //CWK2-0030PT2 削除開始
    ///**
    // * 情報区分ＣＤです。
    // */
    //private int johoKbnCd = NullValueConstants.INT_NULL;
    //
    ///**
    // * ビル名称です。
    // */
    //private String billNm = null;
    //
    ///**
    // * 対応装置名称です。
    // */
    //private String taiouSotNm = null;
    //
    ///**
    // * 監視装置名称です。
    // */
    //private String sotNm2 = null;
    //
    ///**
    // * 号器です。
    // */
    //private int goki = NullValueConstants.INT_NULL;
    //
    ///**
    // * 資産管理会社名称です。
    // */
    //private String sisnkaiTaNm = null;
    //
    ///**
    // * 資産管理事業所名称です。
    // */
    //private String sisnjgshNm = null;
    //CWK2-0030PT2 削除終了

    /**
     * エラー内容(排他)です。
     */
    private boolean errorNaiyoLock = false;
//  CWK2-0018SP 追加終了
//  CWK2-0171SI4 追加終了
    /**
     * 警報分析結果フラグです。
     * 対応警報分析での１次・２次解析の結果を保持します。
     */
    private boolean alarmAnalyzeFlg = false;
//  CWK2-0171SI4 追加終了
//  CWK2-0018SP 追加開始
    /**
     * トランザクションポイント（配信先）です。
     * 配信先のトランザクション進捗を管理します。
     */
    private int tranPointPublish = 0;

    /**
     * トランザクションポイント（配信処理）です。
     * 配信処理のトランザクション進捗を管理します。
     */
    private int tranPointPublishFunc = 0;

    /**
     * 配信先リストです。
     */
    private ArrayList publishDataList = null;

    /**
     * 配信区分リストです。
     */
    private ArrayList publishKbnList = null;

    /**
     * 配信結果です。
     */
    private int publishResult = NullValueConstants.INT_NULL;

    /**
     * 連絡・情報配信履歴ＩＤです。
     */
    private String renHaisnSId = null;
//  CWK2-0018SP 追加開始

    //CWK2-0030PT2 追加開始
    /**
     * 対応登録情報です。
     */
    private SupportEntryInfoBO supportEntryInfo = null;
    //CWK2-0030PT2 追加終了

    //CWK2-0161SP 追加開始
    /**
     * 対応基本ＩＤ（採番値）です。
     */
    private long taiouIdTmp = NullValueConstants.LONG_NULL;
    //CWK2-0161SP 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EditInfoAlarmBO() {
    }

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage  コピーの基になるメッセージ
     */
    public EditInfoAlarmBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

//  CWK2-0018SP 削除開始
//
//    /**
//     * <p>[概 要] 警報情報数を取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 警報情報数
//     */
//    public String getAlarmInfoNum() {
//        return alarmInfoNum;
//    }
//
//    /**
//     * <p>[概 要] 警報情報数を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newAlarmInfoNum 警報情報数
//     */
//    public void setAlarmInfoNum(String newAlarmInfoNum) {
//        alarmInfoNum = newAlarmInfoNum;
//    }
//
//    /**
//     * <p>[概 要] 自動対応管理フラグを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 自動対応管理フラグ
//     */
//    public String getAutoDelivFlg() {
//        return autoDelivFlg;
//    }
//
//    /**
//     * <p>[概 要] 自動対応管理フラグを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newAutoDelivFlg 自動対応管理フラグ
//     */
//    public void setAutoDelivFlg(String newAutoDelivFlg) {
//        autoDelivFlg = newAutoDelivFlg;
//    }
//
//    /**
//     * <p>[概 要] 自動対応管理フラグを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 自動対応管理フラグ
//     */
//    public String getAutoTaioFlg() {
//        return autoTaioFlg;
//    }
//
//    /**
//     * <p>[概 要] 自動対応管理フラグを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newAutoTaioFlg 自動対応管理フラグ
//     */
//    public void setAutoTaioFlg(String newAutoTaioFlg) {
//        autoTaioFlg = newAutoTaioFlg;
//    }
//
//    /**
//     * <p>[概 要] ビルＩＤを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return ビルＩＤ
//     */
//    public String getBillId() {
//        return billId;
//    }
//
//    /**
//     * <p>[概 要] ビルＩＤを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newBillId ビルＩＤ
//     */
//    public void setBillId(String newBillId) {
//        billId = newBillId;
//    }
//
//    /**
//     * <p>[概 要] ビル履歴ＩＤを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return ビル履歴ＩＤ
//     */
//    public String getBillRid() {
//        return billRid;
//    }
//
//    /**
//     * <p>[概 要] ビル履歴ＩＤを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newBillRid ビル履歴ＩＤ
//     */
//    public void setBillRid(String newBillRid) {
//        billRid = newBillRid;
//    }
//
//    /**
//     * <p>[概 要] Ｂ系マスク中フラグを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return Ｂ系マスク中フラグ
//     */
//    public String getBkeiFlg() {
//        return bkeiFlg;
//    }
//
//    /**
//     * <p>[概 要] Ｂ系マスク中フラグを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newBkeiFlg Ｂ系マスク中フラグ
//     */
//    public void setBkeiFlg(String newBkeiFlg) {
//        bkeiFlg = newBkeiFlg;
//    }
//
//    /**
//     * <p>[概 要] ビルランクＣＤを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return ビルランクＣＤ
//     */
//    public String getBlbankCd() {
//        return blbankCd;
//    }
//
//    /**
//     * <p>[概 要] ビルランクＣＤを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newBlbankCd ビルランクＣＤ
//     */
//    public void setBlbankCd(String newBlbankCd) {
//        blbankCd = newBlbankCd;
//    }
//
//    /**
//     * <p>[概 要] センタ接続装置ＩＤを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return センタ接続装置ＩＤ
//     */
//    public String getCenterDivId() {
//        return centerDivId;
//    }
//
//    /**
//     * <p>[概 要] センタ接続装置ＩＤを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newCenterDivId センタ接続装置ＩＤ
//     */
//    public void setCenterDivId(String newCenterDivId) {
//        centerDivId = newCenterDivId;
//    }
//
//    /**
//     * <p>[概 要] 地気ＩＤを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 地気ＩＤ
//     */
//    public String getChikiId() {
//        return chikiId;
//    }
//
//    /**
//     * <p>[概 要] 地気ＩＤを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newChikiId 地気ＩＤ
//     */
//    public void setChikiId(String newChikiId) {
//        chikiId = newChikiId;
//    }
//
//    /**
//     * <p>[概 要] 県域支店ＣＤを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 県域支店ＣＤ
//     */
//    public String getEigyoCd() {
//        return eigyoCd;
//    }
//
//    /**
//     * <p>[概 要] 県域支店ＣＤを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newEigyoCd 県域支店ＣＤ
//     */
//
//    public void setEigyoCd(String newEigyoCd) {
//        eigyoCd = newEigyoCd;
//    }
//
//    /**
//     * <p>[概 要] 県域支店履歴ＩＤを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 県域支店履歴ＩＤ
//     */
//    public String getEigyoRid() {
//        return eigyoRid;
//    }
//
//    /**
//     * <p>[概 要] 県域支店履歴ＩＤを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newEigyoRid 県域支店履歴ＩＤ
//     */
//
//    public void setEigyoRid(String newEigyoRid) {
//        eigyoRid = newEigyoRid;
//    }
//
//    /**
//     * <p>[概 要] 遠隔試験中フラグを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 遠隔試験中フラグ
//     */
//    public String getEnsikenFlg() {
//        return ensikenFlg;
//    }
//
//    /**
//     * <p>[概 要] 遠隔試験中フラグを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newEnsikenFlg 遠隔試験中フラグ
//     */
//    public void setEnsikenFlg(String newEnsikenFlg) {
//        ensikenFlg = newEnsikenFlg;
//    }
//
//    /**
//     * <p>[概 要] エラーコードを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return エラーコード
//     */
//    public String getErrCd() {
//        return errCd;
//    }
//
//    /**
//     * <p>[概 要] エラーコードを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newErrCd エラーコード
//     */
//    public void setErrCd(String newErrCd) {
//        errCd = newErrCd;
//    }
//
//    /**
//     * <p>[概 要] 設置フロアＣＤを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 設置フロアＣＤ
//     */
//    public String getFloorCd() {
//        return floorCd;
//    }
//
//    /**
//     * <p>[概 要] 設置フロアＣＤを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newFloorCd 設置フロアＣＤ
//     */
//    public void setFloorCd(String newFloorCd) {
//        floorCd = newFloorCd;
//    }
//
//    /**
//     * <p>[概 要] 設置フロア名称を取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 設置フロア名称
//     */
//    public String getFloorNm() {
//        return floorNm;
//    }
//
//    /**
//     * <p>[概 要] 設置フロア名称を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newFloorNm 設置フロア名称
//     */
//    public void setFloorNm(String newFloorNm) {
//        floorNm = newFloorNm;
//    }
//
//    /**
//     * <p>[概 要] 発生・復旧フラグ（チェック後）を取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 発生・復旧フラグ（チェック後）
//     */
//    public String getGenRestFlgHchkAfter() {
//        return genRestFlgHchkAfter;
//    }
//
//    /**
//     * <p>[概 要] 発生・復旧フラグ（チェック後）を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newGenRestFlgHchkAfter 発生・復旧フラグ（チェック後）
//     */
//    public void setGenRestFlgHchkAfter(String newGenRestFlgHchkAfter) {
//        genRestFlgHchkAfter = newGenRestFlgHchkAfter;
//    }
//
//    /**
//     * <p>[概 要] 発生・復旧フラグを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 発生・復旧フラグ
//     */
//    public String getHeHuFlg() {
//        return heHuFlg;
//    }
//
//    /**
//     * <p>[概 要] 発生・復旧フラグを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newHeHuFlg 発生・復旧フラグ
//     */
//    public void setHeHuFlg(String newHeHuFlg) {
//        heHuFlg = newHeHuFlg;
//    }
//
//    /**
//     * <p>[概 要] 放電マスク中フラグを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 放電マスク中フラグ
//     */
//    public String getHoudenFlg() {
//        return houdenFlg;
//    }
//
//    /**
//     * <p>[概 要] 放電マスク中フラグを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newHoudenFlg 放電マスク中フラグ
//     */
//    public void setHoudenFlg(String newHoudenFlg) {
//        houdenFlg = newHoudenFlg;
//    }
//
//    /**
//     * <p>[概 要] 警報日時識別を取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 警報日時識別
//     */
//    public String getKeihodtSbt() {
//        return keihodtSbt;
//    }
//
//    /**
//     * <p>[概 要] 警報日時識別を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newKeihodtSbt 警報日時識別
//     */
//    public void setKeihodtSbt(String newKeihodtSbt) {
//        keihodtSbt = newKeihodtSbt;
//    }
//
//    /**
//     * <p>[概 要] 警報マスク中フラグを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 警報マスク中フラグ
//     */
//    public String getKeihoMskcFlg() {
//        return keihoMskcFlg;
//    }
//
//    /**
//     * <p>[概 要] 警報マスク中フラグを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newKeihoMskcFlg 警報マスク中フラグ
//     */
//    public void setKeihoMskcFlg(String newKeihoMskcFlg) {
//        keihoMskcFlg = newKeihoMskcFlg;
//    }
//
//    /**
//     * <p>[概 要] 警報マスクフラグを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 警報マスクフラグ
//     */
//    public String getKeihoMskFlg() {
//        return keihoMskFlg;
//    }
//
//    /**
//     * <p>[概 要] 警報マスクフラグを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newKeihoMskFlg 警報マスクフラグ
//     */
//    public void setKeihoMskFlg(String newKeihoMskFlg) {
//        keihoMskFlg = newKeihoMskFlg;
//    }
//
//    /**
//     * <p>[概 要] 警報識別ＣＤを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 警報識別ＣＤ
//     */
//    public String getKeihoSibtCd() {
//        return keihoSibtCd;
//    }
//
//    /**
//     * <p>[概 要] 警報識別ＣＤを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newKeihoSibtCd 警報識別ＣＤ
//     */
//    public void setKeihoSibtCd(String newKeihoSibtCd) {
//        keihoSibtCd = newKeihoSibtCd;
//    }
//
//    /**
//     * <p>[概 要] 警報識別詳細ＣＤを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 警報識別詳細ＣＤ
//     */
//    public String getKeihoSistCd() {
//        return keihoSistCd;
//    }
//
//    /**
//     * <p>[概 要] 警報識別詳細ＣＤを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newKeihoSistCd 警報識別詳細ＣＤ
//     */
//    public void setKeihoSistCd(String newKeihoSistCd) {
//        keihoSistCd = newKeihoSistCd;
//    }
//
//    /**
//     * <p>[概 要] 警報内容ＣＤ（計測内容ＣＤ）を取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 警報内容ＣＤ（計測内容ＣＤ）
//     */
//    public String getKeihouCd() {
//        return keihouCd;
//    }
//
//    /**
//     * <p>[概 要] 警報内容ＣＤ（計測内容ＣＤ）を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newKeihouCd 警報内容ＣＤ（計測内容ＣＤ）
//     */
//    public void setKeihouCd(String newKeihouCd) {
//        keihouCd = newKeihouCd;
//    }
//
//    /**
//     * <p>[概 要] 警報内容名称（計測内容名称）を取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return keihouNm 警報内容名称（計測内容名称）
//     */
//    public String getKeihouNm() {
//        return keihouNm;
//    }
//
//    /**
//     * <p>[概 要] 警報内容名称（計測内容名称）を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newKeihouNm 警報内容名称（計測内容名称）
//     */
//    public void setKeihouNm(String newKeihouNm) {
//        keihouNm = newKeihouNm;
//    }
//
//    /**
//     * <p>[概 要] 警報種別ＣＤを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 警報種別ＣＤ
//     */
//    public String getKeihousbtCd() {
//        return keihousbtCd;
//    }
//
//    /**
//     * <p>[概 要] 警報種別ＣＤを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newKeihousbtCd 警報種別ＣＤ
//     */
//    public void setKeihousbtCd(String newKeihousbtCd) {
//        keihousbtCd = newKeihousbtCd;
//    }
//
//    /**
//     * <p>[概 要] 警報種別名称を取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 警報種別名称
//     */
//    public String getKeihousbtNm() {
//        return keihousbtNm;
//    }
//
//    /**
//     * <p>[概 要] 警報種別名称を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newKeihousbtNm 警報種別名称
//     */
//    public void setKeihousbtNm(String newKeihousbtNm) {
//        keihousbtNm = newKeihousbtNm;
//    }
//
//    /**
//     * <p>[概 要] 計測値を取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 計測値
//     */
//    public String getKeisoku() {
//        return keisoku;
//    }
//
//    /**
//     * <p>[概 要] 計測値を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newKeisoku 計測値
//     */
//    public void setKeisoku(String newKeisoku) {
//        keisoku = newKeisoku;
//    }
//
//    /**
//     * <p>[概 要] 計測値を取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 計測値
//     */
//    public String getKeisoku2() {
//        return keisoku2;
//    }
//
//    /**
//     * <p>[概 要] 計測値を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newKeisoku2 計測値
//     */
//    public void setKeisoku2(String newKeisoku2) {
//        keisoku2 = newKeisoku2;
//    }
//
//    /**
//     * <p>[概 要] 計測内容ＣＤを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 計測内容ＣＤ
//     */
//    public String getKeisokuCd() {
//        return keisokuCd;
//    }
//
//    /**
//     * <p>[概 要] 計測内容ＣＤを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newKeisokuCd 計測内容ＣＤ
//     */
//    public void setKeisokuCd(String newKeisokuCd) {
//        keisokuCd = newKeisokuCd;
//    }
//
//    /**
//     * <p>[概 要] 計測値エラーコードを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 計測値エラーコード
//     */
//    public String getKeisokuErrCd() {
//        return keisokuErrCd;
//    }
//
//    /**
//     * <p>[概 要] 計測値エラーコードを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newKeisokuErrCd 計測値エラーコード
//     */
//    public void setKeisokuErrCd(String newKeisokuErrCd) {
//        keisokuErrCd = newKeisokuErrCd;
//    }
//
//    /**
//     * <p>[概 要] 計測値エラーコードを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 計測値エラーコード
//     */
//    public String getKeisokuErrCd2() {
//        return keisokuErrCd2;
//    }
//
//    /**
//     * <p>[概 要] 計測値エラーコードを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newKeisokuErrCd2 計測値エラーコード
//     */
//    public void setKeisokuErrCd2(String newKeisokuErrCd2) {
//        keisokuErrCd2 = newKeisokuErrCd2;
//    }
//
//  CWK2-0115PT2 修正開始
    /**
     * <p>[概 要] 警報計測値グループＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報計測値グループＩＤ
     */
    public long getKeisokuGid() {
        return keisokuGid;
    }

    /**
     * <p>[概 要] 警報計測値グループＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuGid 警報計測値グループＩＤ
     */
    public void setKeisokuGid(long newKeisokuGid) {
        keisokuGid = newKeisokuGid;
    }
//  CWK2-0115PT2 修正終了
//
//    /**
//     * <p>[概 要] 計測ＩＤを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 計測ＩＤ
//     */
//    public String getKeisokuId() {
//        return keisokuId;
//    }
//
//    /**
//     * <p>[概 要] 計測ＩＤを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newKeisokuId 計測ＩＤ
//     */
//    public void setKeisokuId(String newKeisokuId) {
//        keisokuId = newKeisokuId;
//    }
//
//    /**
//     * <p>[概 要] 計測内容名称を取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 計測内容名称
//     */
//    public String getKeisokuNm2() {
//        return keisokuNm2;
//    }
//
//    /**
//     * <p>[概 要] 計測内容名称を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newKeisokuNm2  計測内容名称
//     */
//    public void setKeisokuNm2(String newKeisokuNm2) {
//        keisokuNm2 = newKeisokuNm2;
//    }
//
//    /**
//     * <p>[概 要] 計測単位ＣＤを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 計測単位ＣＤ
//     */
//    public String getKeisokutaniCd() {
//        return keisokutaniCd;
//    }
//
//    /**
//     * <p>[概 要] 計測単位ＣＤを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newKeisokutaniCd 計測単位ＣＤ
//     */
//    public void setKeisokutaniCd(String newKeisokutaniCd) {
//        keisokutaniCd = newKeisokutaniCd;
//    }
//
//    /**
//     * <p>[概 要] 計測単位名称を取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 計測単位名称
//     */
//    public String getKeisokutaniNm() {
//        return keisokutaniNm;
//    }
//
//    /**
//     * <p>[概 要] 計測単位名称を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newKeisokutaniNm 計測単位名称
//     */
//    public void setKeisokutaniNm(String newKeisokutaniNm) {
//        keisokutaniNm = newKeisokutaniNm;
//    }
//
//    /**
//     * <p>[概 要] 計測端子種別ＣＤを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 計測端子種別ＣＤ
//     */
//    public String getKeisokutansisbtCd() {
//        return keisokutansisbtCd;
//    }
//
//    /**
//     * <p>[概 要] 計測端子種別ＣＤを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newKeisokutansisbtCd 計測端子種別ＣＤ
//     */
//    public void setKeisokutansisbtCd(String newKeisokutansisbtCd) {
//        keisokutansisbtCd = newKeisokutansisbtCd;
//    }
//
//    /**
//     * <p>[概 要] 計測端子種別ＣＤを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 計測端子種別ＣＤ
//     */
//    public String getKeisokutansisbtCd2() {
//        return keisokutansisbtCd2;
//    }
//
//    /**
//     * <p>[概 要] 計測端子種別ＣＤを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newKeisokutansisbtCd2 計測端子種別ＣＤ
//     */
//    public void setKeisokutansisbtCd2(String newKeisokutansisbtCd2) {
//        keisokutansisbtCd2 = newKeisokutansisbtCd2;
//    }
//
//    /**
//     * <p>[概 要] 計測情報数を取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 計測情報数
//     */
//    public String getKesokuInfoNum() {
//        return kesokuInfoNum;
//    }
//
//    /**
//     * <p>[概 要] 計測情報数を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newKesokuInfoNum 計測情報数
//     */
//    public void setKesokuInfoNum(String newKesokuInfoNum) {
//        kesokuInfoNum = newKesokuInfoNum;
//    }
//
//    /**
//     * <p>[概 要] 監視装置履歴ＩＤを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 監視装置履歴ＩＤ
//     */
//    public String getKsouchiRid() {
//        return ksouchiRid;
//    }
//
//    /**
//     * <p>[概 要] 監視装置履歴ＩＤを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newKsouchiRid 監視装置履歴ＩＤ
//     */
//    public void setKsouchiRid(String newKsouchiRid) {
//        ksouchiRid = newKsouchiRid;
//    }
//
//    /**
//     * <p>[概 要] 極性を取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 極性
//     */
//    public String getKyokusei() {
//        return kyokusei;
//    }
//
//    /**
//     * <p>[概 要] 極性を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newKyokusei 極性
//     */
//    public void setKyokusei(String newKyokusei) {
//        kyokusei = newKyokusei;
//    }
//
//    /**
//     * <p>[概 要] 極性を取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 極性
//     */
//    public String getKyokusei2() {
//        return kyokusei2;
//    }
//
//    /**
//     * <p>[概 要] 極性を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newKyokusei2 極性
//     */
//    public void setKyokusei2(String newKyokusei2) {
//        kyokusei2 = newKyokusei2;
//    }
//
//    /**
//     * <p>[概 要] 共有フラグを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 共有フラグ
//     */
//    public String getKyoyuFlg() {
//        return kyoyuFlg;
//    }
//
//    /**
//     * <p>[概 要] 共有フラグを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newKyoyuFlg 共有フラグ
//     */
//    public void setKyoyuFlg(String newKyoyuFlg) {
//        kyoyuFlg = newKyoyuFlg;
//    }
//
//    /**
//     * <p>[概 要] マクロ警報対象フラグを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return マクロ警報対象フラグ
//     */
//    public String getMacroFlg() {
//        return macroFlg;
//    }
//
//    /**
//     * <p>[概 要] マクロ警報対象フラグを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newMacroFlg マクロ警報対象フラグ
//     */
//    public void setMacroFlg(String newMacroFlg) {
//        macroFlg = newMacroFlg;
//    }
//
//    /**
//     * <p>[概 要] 警報ＩＤを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 警報ＩＤ
//     */
//    public String getMacroKeihoId() {
//        return macroKeihoId;
//    }
//
//    /**
//     * <p>[概 要] 警報ＩＤを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newMacroKeihoId 警報ＩＤ
//     */
//    public void setMacroKeihoId(String newMacroKeihoId) {
//        macroKeihoId = newMacroKeihoId;
//    }
//
//    /**
//     * <p>[概 要] 発生中警報ＩＤを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 発生中警報ＩＤ
//     */
//    public long getHAKeihoId() {
//        return hAKeihoId;
//    }
//
//    /**
//     * <p>[概 要] 発生中警報ＩＤを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newHAKeihoId 発生中警報ＩＤ
//     */
//    public void setHAKeihoId(long newHAKeihoId) {
//        hAKeihoId = newHAKeihoId;
//    }
//
//    /**
//     * <p>[概 要] Ｍ系・簡易ＲＥ識別フラグを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return Ｍ系・簡易ＲＥ識別フラグ
//     */
//    public String getMbFlg() {
//        return mbFlg;
//    }
//
//    /**
//     * <p>[概 要] Ｍ系・簡易ＲＥ識別フラグを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newMbFlg Ｍ系・簡易ＲＥ識別フラグ
//     */
//    public void setMbFlg(String newMbFlg) {
//        mbFlg = newMbFlg;
//    }
//
//    /**
//     * <p>[概 要] 未確認画面表示フラグを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 未確認画面表示フラグ
//     */
//    public String getMiKakugamenFlg() {
//        return miKakugamenFlg;
//    }
//
//    /**
//     * <p>[概 要] 未確認画面表示フラグを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newMiKakugamenFlg 未確認画面表示フラグ
//     */
//    public void setMiKakugamenFlg(String newMiKakugamenFlg) {
//        miKakugamenFlg = newMiKakugamenFlg;
//    }
//
//    /**
//     * <p>[概 要] 処理結果を取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 処理結果
//     */
//    public String getProcSvre() {
//        return procSvre;
//    }
//
//    /**
//     * <p>[概 要] 処理結果を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newProcSvre 処理結果
//     */
//    public void setProcSvre(String newProcSvre) {
//        procSvre = newProcSvre;
//    }
//
//    /**
//     * <p>[概 要] ＲＥ試験中フラグを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return ＲＥ試験中フラグ
//     */
//    public String getResikenFlg() {
//        return resikenFlg;
//    }
//
//    /**
//     * <p>[概 要] ＲＥ試験中フラグを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newResikenFlg ＲＥ試験中フラグ
//     */
//    public void setResikenFlg(String newResikenFlg) {
//        resikenFlg = newResikenFlg;
//    }
//
//    /**
//     * <p>[概 要] サービスセンタＣＤを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return サービスセンタＣＤ
//     */
//    public String getScCd() {
//        return scCd;
//    }
//
//    /**
//     * <p>[概 要] サービスセンタＣＤを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newScCd サービスセンタＣＤ
//     */
//    public void setScCd(String newScCd) {
//        scCd = newScCd;
//    }
//
//    /**
//     * <p>[概 要] サービスセンタ履歴ＩＤを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return サービスセンタ履歴ＩＤ
//     */
//    public String getScRid() {
//        return scRid;
//    }
//
//    /**
//     * <p>[概 要] サービスセンタ履歴ＩＤを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newScRid サービスセンタ履歴ＩＤ
//     */
//    public void setScRid(String newScRid) {
//        scRid = newScRid;
//    }
//
//    /**
//     * <p>[概 要] 設定値識別ＣＤを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 設定値識別ＣＤ
//     */
//    public String getSetteisbtCd() {
//        return setteisbtCd;
//    }
//
//    /**
//     * <p>[概 要] 設定値識別ＣＤを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newSetteisbtCd 設定値識別ＣＤ
//     */
//    public void setSetteisbtCd(String newSetteisbtCd) {
//        setteisbtCd = newSetteisbtCd;
//    }
//
//    /**
//     * <p>[概 要] 設定値識別ＣＤを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 設定値識別ＣＤ
//     */
//    public String getSetteisbtCd2() {
//        return setteisbtCd2;
//    }
//
//    /**
//     * <p>[概 要] 設定値識別ＣＤを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newSetteisbtCd2  設定値識別ＣＤ
//     */
//    public void setSetteisbtCd2(String newSetteisbtCd2) {
//        setteisbtCd2 = newSetteisbtCd2;
//    }
//
//    /**
//     * <p>[概 要] 診断グループ識別を取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 診断グループ識別
//     */
//    public String getShindanG() {
//        return shindanG;
//    }
//
//    /**
//     * <p>[概 要] 診断グループ識別を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newShindanG 診断グループ識別
//     */
//    public void setShindanG(String newShindanG) {
//        shindanG = newShindanG;
//    }
//
//    /**
//     * <p>[概 要] 装置試験中フラグを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 装置試験中フラグ
//     */
//    public String getSikenFlg() {
//        return sikenFlg;
//    }
//
//    /**
//     * <p>[概 要] 装置試験中フラグを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newSikenFlg 装置試験中フラグ
//     */
//    public void setSikenFlg(String newSikenFlg) {
//        sikenFlg = newSikenFlg;
//    }
//
//    /**
//     * <p>[概 要] 敷地CDを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 敷地CD
//     */
//    public String getSikitiCd() {
//        return sikitiCd;
//    }
//
//    /**
//     * <p>[概 要] 敷地CDを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newSikitiCd 敷地CD
//     */
//    public void setSikitiCd(String newSikitiCd) {
//        sikitiCd = newSikitiCd;
//    }
//
//    /**
//     * <p>[概 要] しきい値設定値を取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return しきい値設定値
//     */
//    public String getSikiValue() {
//        return sikiValue;
//    }
//
//    /**
//     * <p>[概 要] しきい値設定値を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newSikiValue しきい値設定値
//     */
//    public void setSikiValue(String newSikiValue) {
//        sikiValue = newSikiValue;
//    }
//
//    /**
//     * <p>[概 要] しきい値設定値を取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return しきい値設定値
//     */
//    public String getSikiValue2() {
//        return sikiValue2;
//    }
//
//    /**
//     * <p>[概 要] しきい値設定値を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newSikiValue2 しきい値設定値
//     */
//    public void setSikiValue2(String newSikiValue2) {
//        sikiValue2 = newSikiValue2;
//    }
//
//    /**
//     * <p>[概 要] 新設中試験モードフラグを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 新設中試験モードフラグ
//     */
//    public String getSinsetuFlg() {
//        return sinsetuFlg;
//    }
//
//    /**
//     * <p>[概 要] 新設中試験モードフラグを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newSinsetuFlg 新設中試験モードフラグ
//     */
//    public void setSinsetuFlg(String newSinsetuFlg) {
//        sinsetuFlg = newSinsetuFlg;
//    }
//
//    /**
//     * <p>[概 要] 資産管理事業部ＣＤを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 資産管理事業部ＣＤ
//     */
//    public String getSisnjgbuCd() {
//        return sisnjgbuCd;
//    }
//
//    /**
//     * <p>[概 要] 資産管理事業部ＣＤを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newSisnjgbuCd 資産管理事業部ＣＤ
//     */
//    public void setSisnjgbuCd(String newSisnjgbuCd) {
//        sisnjgbuCd = newSisnjgbuCd;
//    }
//
//    /**
//     * <p>[概 要] 資産管理事業本部ＣＤを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 資産管理事業本部ＣＤ
//     */
//    public String getSisnjghbCd() {
//        return sisnjghbCd;
//    }
//
//    /**
//     * <p>[概 要] 資産管理事業本部ＣＤを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newSisnjghbCd 資産管理事業本部ＣＤ
//     */
//    public void setSisnjghbCd(String newSisnjghbCd) {
//        sisnjghbCd = newSisnjghbCd;
//    }
//
//    /**
//     * <p>[概 要] 資産管理事業所ＣＤを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 資産管理事業所ＣＤ
//     */
//    public String getSisnjgshCd() {
//        return sisnjgshCd;
//    }
//
//    /**
//     * <p>[概 要] 資産管理事業所ＣＤを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newSisnjgshCd 資産管理事業所ＣＤ
//     */
//    public void setSisnjgshCd(String newSisnjgshCd) {
//        sisnjgshCd = newSisnjgshCd;
//    }
//
//    /**
//     * <p>[概 要] 資産管理事業所履歴ＩＤを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 資産管理事業所履歴ＩＤ
//     */
//    public String getSisnjgshRid() {
//        return sisnjgshRid;
//    }
//
//    /**
//     * <p>[概 要] 資産管理事業所履歴ＩＤを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newSisnjgshRid 資産管理事業所履歴ＩＤ
//     */
//    public void setSisnjgshRid(String newSisnjgshRid) {
//        sisnjgshRid = newSisnjgshRid;
//    }
//
//    /**
//     * <p>[概 要] 資産管理会社履歴ＩＤ（ビル）を取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 資産管理会社履歴ＩＤ（ビル）
//     */
//    public String getSisnkaiBkRid() {
//        return sisnkaiBkRid;
//    }
//
//    /**
//     * <p>[概 要] 資産管理会社履歴ＩＤ（ビル）を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newSisnkaiBkRid 資産管理会社履歴ＩＤ（ビル）
//     */
//    public void setSisnkaiBkRid(String newSisnkaiBkRid) {
//        sisnkaiBkRid = newSisnkaiBkRid;
//    }
//
//    /**
//     * <p>[概 要] 資産管理会社ＣＤ（装置）を取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 資産管理会社ＣＤ（装置）
//     */
//    public String getSisnkaiSoCd() {
//        return sisnkaiSoCd;
//    }
//
//    /**
//     * <p>[概 要] 資産管理会社ＣＤ（装置）を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newSisnkaiSoCd 資産管理会社ＣＤ（装置）
//     */
//    public void setSisnkaiSoCd(String newSisnkaiSoCd) {
//        sisnkaiSoCd = newSisnkaiSoCd;
//    }
//
//    /**
//     * <p>[概 要] 資産管理会社履歴ＩＤ（装置）を取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 資産管理会社履歴ＩＤ（装置）
//     */
//    public String getSisnkaiSoRid() {
//        return sisnkaiSoRid;
//    }
//
//    /**
//     * <p>[概 要] 資産管理会社履歴ＩＤ（装置）を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newSisnkaiSoRid 資産管理会社履歴ＩＤ（装置）
//     */
//    public void setSisnkaiSoRid(String newSisnkaiSoRid) {
//        sisnkaiSoRid = newSisnkaiSoRid;
//    }
//
//    /**
//     * <p>[概 要] ブロック支店ＣＤを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return ブロック支店ＣＤ
//     */
//    public String getSitenCd() {
//        return sitenCd;
//    }
//
//    /**
//     * <p>[概 要] ブロック支店ＣＤを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newSitenCd ブロック支店ＣＤ
//     */
//    public void setSitenCd(String newSitenCd) {
//        sitenCd = newSitenCd;
//    }
//
//    /**
//     * <p>[概 要] ブロック支店履歴ＩＤを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return ブロック支店履歴ＩＤ
//     */
//    public String getSitenRid() {
//        return sitenRid;
//    }
//
//    /**
//     * <p>[概 要] ブロック支店履歴ＩＤを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newSitenRid ブロック支店履歴ＩＤ
//     */
//    public void setSitenRid(String newSitenRid) {
//        sitenRid = newSitenRid;
//    }
//
//    /**
//     * <p>[概 要] 監視装置ＩＤを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 監視装置ＩＤ
//     */
//    public String getSotiId() {
//        return sotiId;
//    }
//
//    /**
//     * <p>[概 要] 監視装置ＩＤを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newSotiId 監視装置ＩＤ
//     */
//    public void setSotiId(String newSotiId) {
//        sotiId = newSotiId;
//    }
//
//    /**
//     * <p>[概 要] 監視装置ＩＤ（計測値）を取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 監視装置ＩＤ（計測値）
//     */
//    public String getSotiIdKeisoku() {
//        return sotiIdKeisoku;
//    }
//
//    /**
//     * <p>[概 要] 監視装置ＩＤ（計測値）を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newSotiIdKeisoku 監視装置ＩＤ（計測値）
//     */
//    public void setSotiIdKeisoku(String newSotiIdKeisoku) {
//        sotiIdKeisoku = newSotiIdKeisoku;
//    }
//
//    /**
//     * <p>[概 要] 電文種別を取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 電文種別
//     */
//    public String getSyubetu1() {
//        return syubetu1;
//    }
//
//    /**
//     * <p>[概 要] 電文種別を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newSyubetu1 電文種別
//     */
//    public void setSyubetu1(String newSyubetu1) {
//        syubetu1 = newSyubetu1;
//    }
//
//    /**
//     * <p>[概 要] 対応中フラグを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 対応中フラグ
//     */
//    public String getTaiocyuflg() {
//        return taiocyuflg;
//    }
//
//    /**
//     * <p>[概 要] 対応中フラグを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newTaiocyuflg 対応中フラグ
//     */
//    public void setTaiocyuflg(String newTaiocyuflg) {
//        taiocyuflg = newTaiocyuflg;
//    }
//
//    /**
//     * <p>[概 要] 対応分類ＣＤを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 対応分類ＣＤ
//     */
//    public String getTaioubunruiCd() {
//        return taioubunruiCd;
//    }
//
//    /**
//     * <p>[概 要] 対応分類ＣＤを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newTaioubunruiCd 対応分類ＣＤ
//     */
//    public void setTaioubunruiCd(String newTaioubunruiCd) {
//        taioubunruiCd = newTaioubunruiCd;
//    }
//
//    /**
//     * <p>[概 要] 対応分類名称を取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 対応分類名称
//     */
//    public String getTaioubunruiNm() {
//        return taioubunruiNm;
//    }
//
//    /**
//     * <p>[概 要] 対応分類名称を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newTaioubunruiNm 対応分類名称
//     */
//    public void setTaioubunruiNm(String newTaioubunruiNm) {
//        taioubunruiNm = newTaioubunruiNm;
//    }
//
//    /**
//     * <p>[概 要] 停電マスク中フラグを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 停電マスク中フラグ
//     */
//    public String getTidenmskcFlg() {
//        return tidenmskcFlg;
//    }
//
//    /**
//     * <p>[概 要] 停電マスク中フラグを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newTidenmskcFlg 停電マスク中フラグ
//     */
//    public void setTidenmskcFlg(String newTidenmskcFlg) {
//        tidenmskcFlg = newTidenmskcFlg;
//    }
//
//    /**
//     * <p>[概 要] 停電マスクフラグを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 停電マスクフラグ
//     */
//    public String getTidenmskFlg() {
//        return tidenmskFlg;
//    }
//
//    /**
//     * <p>[概 要] 停電マスクフラグを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newTidenmskFlg 停電マスクフラグ
//     */
//    public void setTidenmskFlg(String newTidenmskFlg) {
//        tidenmskFlg = newTidenmskFlg;
//    }
//
//    /**
//     * <p>[概 要] 地気端子種別ＣＤを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 地気端子種別ＣＤ
//     */
//    public String getTikitansisbtCd() {
//        return tikitansisbtCd;
//    }
//
//    /**
//     * <p>[概 要] 地気端子種別ＣＤを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newTikitansisbtCd 地気端子種別ＣＤ
//     */
//    public void setTikitansisbtCd(String newTikitansisbtCd) {
//        tikitansisbtCd = newTikitansisbtCd;
//    }
//
//    /**
//     * <p>[概 要] 時計情報を取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 時計情報
//     */
//    public Timestamp getTime() {
//        return time;
//    }
//
//    /**
//     * <p>[概 要] 時計情報を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newTime 時計情報
//     */
//    public void setTime(Timestamp newTime) {
//        time = newTime;
//    }
//
//    /**
//     * <p>[概 要] 時間しきい値設定値識別ＣＤを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 時間しきい値設定値識別ＣＤ
//     */
//    public String getTimeThrhldSetupDistingCd() {
//        return timeThrhldSetupDistingCd;
//    }
//
//    /**
//     * <p>[概 要] 時間しきい値設定値識別ＣＤを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newTimeThrhldSetupDistingCd 時間しきい値設定値識別ＣＤ
//     */
//    public void setTimeThrhldSetupDistingCd(String newTimeThrhldSetupDistingCd) {
//        timeThrhldSetupDistingCd = newTimeThrhldSetupDistingCd;
//    }
//
//    /**
//     * <p>[概 要] 時間しきい値１設定値を取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 時間しきい値１設定値
//     */
//    public String getTm1Value() {
//        return tm1Value;
//    }
//
//    /**
//     * <p>[概 要] 時間しきい値１設定値を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newTm1Value 時間しきい値１設定値
//     */
//    public void setTm1Value(String newTm1Value) {
//        tm1Value = newTm1Value;
//    }
//
//    /**
//     * <p>[概 要] 時間しきい値２設定値を取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 時間しきい値２設定値
//     */
//    public String getTm2Value() {
//        return tm2Value;
//    }
//
//    /**
//     * <p>[概 要] 時間しきい値２設定値を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newTm2Value 時間しきい値２設定値
//     */
//    public void setTm2Value(String newTm2Value) {
//        tm2Value = newTm2Value;
//    }
//
//    /**
//     * <p>[概 要] 通信異常マスク中フラグを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 通信異常マスク中フラグ
//     */
//    public String getTushincFlg() {
//        return tushincFlg;
//    }
//
//    /**
//     * <p>[概 要] 通信異常マスク中フラグを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newTushincFlg 通信異常マスク中フラグ
//     */
//    public void setTushincFlg(String newTushincFlg) {
//        tushincFlg = newTushincFlg;
//    }
//
//    /**
//     * <p>[概 要] ユニット数を取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return ユニット数
//     */
//    public String getUnitSu() {
//        return unitSu;
//    }
//
//    /**
//     * <p>[概 要] ユニット数を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newUnitSu ユニット数
//     */
//    public void setUnitSu(String newUnitSu) {
//        unitSu = newUnitSu;
//    }
//
//    /**
//     * <p>[概 要] 情報転送装置ＩＤを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 情報転送装置ＩＤ
//     */
//    public String getXferId() {
//        return xferId;
//    }
//
//    /**
//     * <p>[概 要] 情報転送装置ＩＤを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newXferId 情報転送装置ＩＤ
//     */
//    public void setXferId(String newXferId) {
//        xferId = newXferId;
//    }
//
//    /**
//     * <p>[概 要] 抑止解除種別ＣＤを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 抑止解除種別ＣＤ
//     */
//    public String getYokukaisbtCd() {
//        return yokukaisbtCd;
//    }
//
//    /**
//     * <p>[概 要] 抑止解除種別ＣＤを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newYokukaisbtCd 抑止解除種別ＣＤ
//     */
//    public void setYokukaisbtCd(String newYokukaisbtCd) {
//        yokukaisbtCd = newYokukaisbtCd;
//    }
//
//    /**
//     * <p>[概 要] 抑止解除日時を取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 抑止解除日時
//     */
//    public String getYokusikaijoTime() {
//        return yokusikaijoTime;
//    }
//
//    /**
//     * <p>[概 要] 抑止解除日時を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newYokusikaijoTime 抑止解除日時
//     */
//    public void setYokusikaijoTime(String newYokusikaijoTime) {
//        yokusikaijoTime = newYokusikaijoTime;
//    }
//
//    /**
//     * <p>[概 要] 対応基本IDを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 対応基本ID
//     */
//    public String getTaiouId() {
//        return taiouId;
//    }
//
//    /**
//     * <p>[概 要] 対応基本IDを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newTaiouId 対応基本ID
//     */
//    public void setTaiouId(String newTaiouId) {
//        taiouId = newTaiouId;
//    }
//
//    /**
//     * <p>[概 要] 計測情報(リスト)を取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 計測情報(リスト)
//     */
//    public ArrayList getListKeisoku() {
//        return listKeisoku;
//    }
//
//    /**
//     * <p>[概 要] 計測情報(リスト)を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newListKeisoku 計測情報(リスト)
//     */
//    public void setListKeisoku(ArrayList newListKeisoku) {
//        listKeisoku = newListKeisoku;
//    }
//
//    /**
//     * <p>[概 要] 計測情報(リスト)を追加します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newMeasValAlarmInfoBO 計測情報
//     */
//    public void addListKeisoku(MeasValAlarmInfoBO newMeasValAlarmInfoBO) {
//        listKeisoku.add(newMeasValAlarmInfoBO);
//    }
//
//    /**
//     * <p>[概 要] SNMP判定値を取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return SNMP判定値
//     */
//    public boolean getSnmpFlg() {
//        return snmpFlg;
//    }
//
//    /**
//     * <p>[概 要] SNMP判定値を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newSnmpFlg SNMP判定値
//     */
//    public void setSnmpFlg(boolean newSnmpFlg) {
//        snmpFlg = newSnmpFlg;
//    }
//
//  CWK2-0018SP 削除終了

//  CWK2-0018SP 追加開始
//    /**
//     * <p>[概 要] 警報情報数を取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 警報情報数
//     */
//    public String getAlarmInfoNum() {
//        return alarmInfoNum;
//    }

//    /**
//     * <p>[概 要] 警報情報数を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newAlarmInfoNum 警報情報数
//     */
//    public void setAlarmInfoNum(String newAlarmInfoNum) {
//        alarmInfoNum = newAlarmInfoNum;
//    }

    /**
     * <p>[概 要] 自動対応管理フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自動対応管理フラグ
     */
    public int getAutoDelivFlg() {
        return autoDelivFlg;
    }

    /**
     * <p>[概 要] 自動対応管理フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAutoDelivFlg 自動対応管理フラグ
     */
    public void setAutoDelivFlg(int newAutoDelivFlg) {
        autoDelivFlg = newAutoDelivFlg;
    }

    /**
     * <p>[概 要] 自動対応管理フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自動対応管理フラグ
     */
    public int getAutoTaioFlg() {
        return autoTaioFlg;
    }

    /**
     * <p>[概 要] 自動対応管理フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAutoTaioFlg 自動対応管理フラグ
     */
    public void setAutoTaioFlg(int newAutoTaioFlg) {
        autoTaioFlg = newAutoTaioFlg;
    }

    /**
     * <p>[概 要] ビルＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] ビルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルＩＤ
     */
    public void setBillId(String newBillId) {
        billId = newBillId;
    }

    /**
     * <p>[概 要] ビル履歴ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル履歴ＩＤ
     */
    public long getBillRid() {
        return billRid;
    }

    /**
     * <p>[概 要] ビル履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillRid ビル履歴ＩＤ
     */
    public void setBillRid(long newBillRid) {
        billRid = newBillRid;
    }

    /**
     * <p>[概 要] Ｂ系マスク中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Ｂ系マスク中フラグ
     */
    public int getBkeiFlg() {
        return bkeiFlg;
    }

    /**
     * <p>[概 要] Ｂ系マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBkeiFlg Ｂ系マスク中フラグ
     */
    public void setBkeiFlg(int newBkeiFlg) {
        bkeiFlg = newBkeiFlg;
    }

    /**
     * <p>[概 要] ビルランクＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランクＣＤ
     */
    public int getBlbankCd() {
        return blbankCd;
    }

    /**
     * <p>[概 要] ビルランクＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBlbankCd ビルランクＣＤ
     */
    public void setBlbankCd(int newBlbankCd) {
        blbankCd = newBlbankCd;
    }

    /**
     * <p>[概 要] センタ接続装置ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return センタ接続装置ＩＤ
     */
    public String getCenterDivId() {
        return centerDivId;
    }

    /**
     * <p>[概 要] センタ接続装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCenterDivId センタ接続装置ＩＤ
     */
    public void setCenterDivId(String newCenterDivId) {
        centerDivId = newCenterDivId;
    }

    /**
     * <p>[概 要] 地気ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 地気ＩＤ
     */
    public String getChikiId() {
        return chikiId;
    }

    /**
     * <p>[概 要] 地気ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newChikiId 地気ＩＤ
     */
    public void setChikiId(String newChikiId) {
        chikiId = newChikiId;
    }

    /**
     * <p>[概 要] 県域支店ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店ＣＤ
     */
    public int getEigyoCd() {
        return eigyoCd;
    }

    /**
     * <p>[概 要] 県域支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCd 県域支店ＣＤ
     */

    public void setEigyoCd(int newEigyoCd) {
        eigyoCd = newEigyoCd;
    }

    /**
     * <p>[概 要] 県域支店履歴ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店履歴ＩＤ
     */
    public long getEigyoRid() {
        return eigyoRid;
    }

    /**
     * <p>[概 要] 県域支店履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoRid 県域支店履歴ＩＤ
     */

    public void setEigyoRid(long newEigyoRid) {
        eigyoRid = newEigyoRid;
    }

    /**
     * <p>[概 要] 遠隔試験中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔試験中フラグ
     */
    public int getEnsikenFlg() {
        return ensikenFlg;
    }

    /**
     * <p>[概 要] 遠隔試験中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEnsikenFlg 遠隔試験中フラグ
     */
    public void setEnsikenFlg(int newEnsikenFlg) {
        ensikenFlg = newEnsikenFlg;
    }

    /**
     * <p>[概 要] エラーコードを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エラーコード
     */
    public int getErrCd() {
        return errCd;
    }

    /**
     * <p>[概 要] エラーコードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newErrCd エラーコード
     */
    public void setErrCd(int newErrCd) {
        errCd = newErrCd;
    }

    /**
     * <p>[概 要] 設置フロアＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロアＣＤ
     */
    public int getFloorCd() {
        return floorCd;
    }

    /**
     * <p>[概 要] 設置フロアＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorCd 設置フロアＣＤ
     */
    public void setFloorCd(int newFloorCd) {
        floorCd = newFloorCd;
    }

    /**
     * <p>[概 要] 設置フロア名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロア名称
     */
    public String getFloorNm() {
        return floorNm;
    }

    /**
     * <p>[概 要] 設置フロア名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorNm 設置フロア名称
     */
    public void setFloorNm(String newFloorNm) {
        floorNm = newFloorNm;
    }

    /**
     * <p>[概 要] 発生・復旧フラグ（チェック後）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生・復旧フラグ（チェック後）
     */
    public int getGenRestFlgHchkAfter() {
        return genRestFlgHchkAfter;
    }

    /**
     * <p>[概 要] 発生・復旧フラグ（チェック後）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenRestFlgHchkAfter 発生・復旧フラグ（チェック後）
     */
    public void setGenRestFlgHchkAfter(int newGenRestFlgHchkAfter) {
        genRestFlgHchkAfter = newGenRestFlgHchkAfter;
    }

    /**
     * <p>[概 要] 発生・復旧フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生・復旧フラグ
     */
    public int getHeHuFlg() {
        return heHuFlg;
    }

    /**
     * <p>[概 要] 発生・復旧フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHeHuFlg 発生・復旧フラグ
     */
    public void setHeHuFlg(int newHeHuFlg) {
        heHuFlg = newHeHuFlg;
    }

    /**
     * <p>[概 要] 放電マスク中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 放電マスク中フラグ
     */
    public int getHoudenFlg() {
        return houdenFlg;
    }

    /**
     * <p>[概 要] 放電マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHoudenFlg 放電マスク中フラグ
     */
    public void setHoudenFlg(int newHoudenFlg) {
        houdenFlg = newHoudenFlg;
    }

    /**
     * <p>[概 要] 警報日時識別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報日時識別
     */
    public int getKeihodtSbt() {
        return keihodtSbt;
    }

    /**
     * <p>[概 要] 警報日時識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihodtSbt 警報日時識別
     */
    public void setKeihodtSbt(int newKeihodtSbt) {
        keihodtSbt = newKeihodtSbt;
    }

    /**
     * <p>[概 要] 警報マスク中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報マスク中フラグ
     */
    public int getKeihoMskcFlg() {
        return keihoMskcFlg;
    }

    /**
     * <p>[概 要] 警報マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoMskcFlg 警報マスク中フラグ
     */
    public void setKeihoMskcFlg(int newKeihoMskcFlg) {
        keihoMskcFlg = newKeihoMskcFlg;
    }

    /**
     * <p>[概 要] 警報マスクフラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報マスクフラグ
     */
    public int getKeihoMskFlg() {
        return keihoMskFlg;
    }

    /**
     * <p>[概 要] 警報マスクフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoMskFlg 警報マスクフラグ
     */
    public void setKeihoMskFlg(int newKeihoMskFlg) {
        keihoMskFlg = newKeihoMskFlg;
    }

    /**
     * <p>[概 要] 警報識別ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別ＣＤ
     */
    public int getKeihoSibtCd() {
        return keihoSibtCd;
    }

    /**
     * <p>[概 要] 警報識別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSibtCd 警報識別ＣＤ
     */
    public void setKeihoSibtCd(int newKeihoSibtCd) {
        keihoSibtCd = newKeihoSibtCd;
    }

    /**
     * <p>[概 要] 警報識別詳細ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別詳細ＣＤ
     */
    public int getKeihoSistCd() {
        return keihoSistCd;
    }

    /**
     * <p>[概 要] 警報識別詳細ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSistCd 警報識別詳細ＣＤ
     */
    public void setKeihoSistCd(int newKeihoSistCd) {
        keihoSistCd = newKeihoSistCd;
    }

    /**
     * <p>[概 要] 警報内容ＣＤ（計測内容ＣＤ）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容ＣＤ（計測内容ＣＤ）
     */
    public int getKeihouCd() {
        return keihouCd;
    }

    /**
     * <p>[概 要] 警報内容ＣＤ（計測内容ＣＤ）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouCd 警報内容ＣＤ（計測内容ＣＤ）
     */
    public void setKeihouCd(int newKeihouCd) {
        keihouCd = newKeihouCd;
    }

    /**
     * <p>[概 要] 警報内容名称（計測内容名称）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return keihouNm 警報内容名称（計測内容名称）
     */
    public String getKeihouNm() {
        return keihouNm;
    }

    /**
     * <p>[概 要] 警報内容名称（計測内容名称）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouNm 警報内容名称（計測内容名称）
     */
    public void setKeihouNm(String newKeihouNm) {
        keihouNm = newKeihouNm;
    }

    /**
     * <p>[概 要] 警報種別ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別ＣＤ
     */
    public int getKeihousbtCd() {
        return keihousbtCd;
    }

    /**
     * <p>[概 要] 警報種別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihousbtCd 警報種別ＣＤ
     */
    public void setKeihousbtCd(int newKeihousbtCd) {
        keihousbtCd = newKeihousbtCd;
    }

    /**
     * <p>[概 要] 警報種別名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別名称
     */
    public String getKeihousbtNm() {
        return keihousbtNm;
    }

    /**
     * <p>[概 要] 警報種別名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihousbtNm 警報種別名称
     */
    public void setKeihousbtNm(String newKeihousbtNm) {
        keihousbtNm = newKeihousbtNm;
    }

    /**
     * <p>[概 要] 計測値を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値
     */
    public String getKeisoku() {
        return keisoku;
    }

    /**
     * <p>[概 要] 計測値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisoku 計測値
     */
    public void setKeisoku(String newKeisoku) {
        keisoku = newKeisoku;
    }

//    /**
//     * <p>[概 要] 計測値を取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 計測値
//     */
//    public String getKeisoku2() {
//        return keisoku2;
//    }

//    /**
//     * <p>[概 要] 計測値を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newKeisoku2 計測値
//     */
//    public void setKeisoku2(String newKeisoku2) {
//        keisoku2 = newKeisoku2;
//    }

//    /**
//     * <p>[概 要] 計測内容ＣＤを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 計測内容ＣＤ
//     */
//    public String getKeisokuCd() {
//        return keisokuCd;
//    }

//    /**
//     * <p>[概 要] 計測内容ＣＤを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newKeisokuCd 計測内容ＣＤ
//     */
//    public void setKeisokuCd(String newKeisokuCd) {
//        keisokuCd = newKeisokuCd;
//    }

    /**
     * <p>[概 要] 計測値エラーコードを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値エラーコード
     */
    public int getKeisokuErrCd() {
        return keisokuErrCd;
    }

    /**
     * <p>[概 要] 計測値エラーコードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuErrCd 計測値エラーコード
     */
    public void setKeisokuErrCd(int newKeisokuErrCd) {
        keisokuErrCd = newKeisokuErrCd;
    }

//    /**
//     * <p>[概 要] 計測値エラーコードを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 計測値エラーコード
//     */
//    public String getKeisokuErrCd2() {
//        return keisokuErrCd2;
//    }

//    /**
//     * <p>[概 要] 計測値エラーコードを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newKeisokuErrCd2 計測値エラーコード
//     */
//    public void setKeisokuErrCd2(String newKeisokuErrCd2) {
//        keisokuErrCd2 = newKeisokuErrCd2;
//    }

//    /**
//     * <p>[概 要] 警報計測値グループＩＤを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 警報計測値グループＩＤ
//     */
//    public String getKeisokuGid() {
//        return keisokuGid;
//    }

//    /**
//     * <p>[概 要] 警報計測値グループＩＤを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newKeisokuGid 警報計測値グループＩＤ
//     */
//    public void setKeisokuGid(String newKeisokuGid) {
//        keisokuGid = newKeisokuGid;
//    }

    /**
     * <p>[概 要] 計測ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測ＩＤ
     */
    public String getKeisokuId() {
        return keisokuId;
    }

    /**
     * <p>[概 要] 計測ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuId 計測ＩＤ
     */
    public void setKeisokuId(String newKeisokuId) {
        keisokuId = newKeisokuId;
    }

//    /**
//     * <p>[概 要] 計測内容名称を取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 計測内容名称
//     */
//    public String getKeisokuNm2() {
//        return keisokuNm2;
//    }
//
//    /**
//     * <p>[概 要] 計測内容名称を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newKeisokuNm2  計測内容名称
//     */
//    public void setKeisokuNm2(String newKeisokuNm2) {
//        keisokuNm2 = newKeisokuNm2;
//    }

    /**
     * <p>[概 要] 計測単位ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測単位ＣＤ
     */
    public int getKeisokutaniCd() {
        return keisokutaniCd;
    }

    /**
     * <p>[概 要] 計測単位ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokutaniCd 計測単位ＣＤ
     */
    public void setKeisokutaniCd(int newKeisokutaniCd) {
        keisokutaniCd = newKeisokutaniCd;
    }

    /**
     * <p>[概 要] 計測単位名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測単位名称
     */
    public String getKeisokutaniNm() {
        return keisokutaniNm;
    }

    /**
     * <p>[概 要] 計測単位名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokutaniNm 計測単位名称
     */
    public void setKeisokutaniNm(String newKeisokutaniNm) {
        keisokutaniNm = newKeisokutaniNm;
    }

    /**
     * <p>[概 要] 計測端子種別ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測端子種別ＣＤ
     */
    public int getKeisokutansisbtCd() {
        return keisokutansisbtCd;
    }

    /**
     * <p>[概 要] 計測端子種別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokutansisbtCd 計測端子種別ＣＤ
     */
    public void setKeisokutansisbtCd(int newKeisokutansisbtCd) {
        keisokutansisbtCd = newKeisokutansisbtCd;
    }

//    /**
//     * <p>[概 要] 計測端子種別ＣＤを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 計測端子種別ＣＤ
//     */
//    public String getKeisokutansisbtCd2() {
//        return keisokutansisbtCd2;
//    }
//
//    /**
//     * <p>[概 要] 計測端子種別ＣＤを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newKeisokutansisbtCd2 計測端子種別ＣＤ
//     */
//    public void setKeisokutansisbtCd2(String newKeisokutansisbtCd2) {
//        keisokutansisbtCd2 = newKeisokutansisbtCd2;
//    }

//    /**
//     * <p>[概 要] 計測情報数を取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 計測情報数
//     */
//    public String getKesokuInfoNum() {
//        return kesokuInfoNum;
//    }
//
//    /**
//     * <p>[概 要] 計測情報数を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newKesokuInfoNum 計測情報数
//     */
//    public void setKesokuInfoNum(String newKesokuInfoNum) {
//        kesokuInfoNum = newKesokuInfoNum;
//    }

    /**
     * <p>[概 要] 監視装置履歴ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置履歴ＩＤ
     */
    public long getKsouchiRid() {
        return ksouchiRid;
    }

    /**
     * <p>[概 要] 監視装置履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKsouchiRid 監視装置履歴ＩＤ
     */
    public void setKsouchiRid(long newKsouchiRid) {
        ksouchiRid = newKsouchiRid;
    }

    /**
     * <p>[概 要] 極性を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 極性
     */
    public String getKyokusei() {
        return kyokusei;
    }

    /**
     * <p>[概 要] 極性を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKyokusei 極性
     */
    public void setKyokusei(String newKyokusei) {
        kyokusei = newKyokusei;
    }

//    /**
//     * <p>[概 要] 極性を取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 極性
//     */
//    public String getKyokusei2() {
//        return kyokusei2;
//    }
//
//    /**
//     * <p>[概 要] 極性を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newKyokusei2 極性
//     */
//    public void setKyokusei2(String newKyokusei2) {
//        kyokusei2 = newKyokusei2;
//    }

    /**
     * <p>[概 要] 共有フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 共有フラグ
     */
    public int getKyoyuFlg() {
        return kyoyuFlg;
    }

    /**
     * <p>[概 要] 共有フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKyoyuFlg 共有フラグ
     */
    public void setKyoyuFlg(int newKyoyuFlg) {
        kyoyuFlg = newKyoyuFlg;
    }

    /**
     * <p>[概 要] マクロ警報対象フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return マクロ警報対象フラグ
     */
    public int getMacroFlg() {
        return macroFlg;
    }

    /**
     * <p>[概 要] マクロ警報対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMacroFlg マクロ警報対象フラグ
     */
    public void setMacroFlg(int newMacroFlg) {
        macroFlg = newMacroFlg;
    }

    /**
     * <p>[概 要] 警報ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報ＩＤ
     */
    public long getKeihoId() {
        return keihoId;
    }

    /**
     * <p>[概 要] 警報ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoId 警報ＩＤ
     */
    public void setKeihoId(long newKeihoId) {
        keihoId = newKeihoId;
    }

    /**
     * <p>[概 要] 発生中警報ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報ＩＤ
     */
    public long getHAKeihoId() {
        return hAKeihoId;
    }

    /**
     * <p>[概 要] 発生中警報ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHAKeihoId 発生中警報ＩＤ
     */
    public void setHAKeihoId(long newHAKeihoId) {
        hAKeihoId = newHAKeihoId;
    }

    /**
     * <p>[概 要] Ｍ系・簡易ＲＥ識別フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Ｍ系・簡易ＲＥ識別フラグ
     */
    public int getMbFlg() {
        return mbFlg;
    }

    /**
     * <p>[概 要] Ｍ系・簡易ＲＥ識別フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMbFlg Ｍ系・簡易ＲＥ識別フラグ
     */
    public void setMbFlg(int newMbFlg) {
        mbFlg = newMbFlg;
    }

//    /**
//     * <p>[概 要] 未確認画面表示フラグを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 未確認画面表示フラグ
//     */
//    public String getMiKakugamenFlg() {
//        return miKakugamenFlg;
//    }
//
//    /**
//     * <p>[概 要] 未確認画面表示フラグを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newMiKakugamenFlg 未確認画面表示フラグ
//     */
//    public void setMiKakugamenFlg(String newMiKakugamenFlg) {
//        miKakugamenFlg = newMiKakugamenFlg;
//    }

    /**
     * <p>[概 要] 処理結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理結果
     */
    public int getProcSvre() {
        return procSvre;
    }

    /**
     * <p>[概 要] 処理結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newProcSvre 処理結果
     */
    public void setProcSvre(int newProcSvre) {
        procSvre = newProcSvre;
    }

    /**
     * <p>[概 要] ＲＥ試験中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＲＥ試験中フラグ
     */
    public int getResikenFlg() {
        return resikenFlg;
    }

    /**
     * <p>[概 要] ＲＥ試験中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResikenFlg ＲＥ試験中フラグ
     */
    public void setResikenFlg(int newResikenFlg) {
        resikenFlg = newResikenFlg;
    }

    /**
     * <p>[概 要] サービスセンタＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタＣＤ
     */
    public int getScCd() {
        return scCd;
    }

    /**
     * <p>[概 要] サービスセンタＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScCd サービスセンタＣＤ
     */
    public void setScCd(int newScCd) {
        scCd = newScCd;
    }

    /**
     * <p>[概 要] サービスセンタ履歴ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタ履歴ＩＤ
     */
    public long getScRid() {
        return scRid;
    }

    /**
     * <p>[概 要] サービスセンタ履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScRid サービスセンタ履歴ＩＤ
     */
    public void setScRid(long newScRid) {
        scRid = newScRid;
    }

    /**
     * <p>[概 要] 設定値識別ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定値識別ＣＤ
     */
    public int getSetteisbtCd() {
        return setteisbtCd;
    }

    /**
     * <p>[概 要] 設定値識別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetteisbtCd 設定値識別ＣＤ
     */
    public void setSetteisbtCd(int newSetteisbtCd) {
        setteisbtCd = newSetteisbtCd;
    }

//    /**
//     * <p>[概 要] 設定値識別ＣＤを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 設定値識別ＣＤ
//     */
//    public String getSetteisbtCd2() {
//        return setteisbtCd2;
//    }
//
//    /**
//     * <p>[概 要] 設定値識別ＣＤを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newSetteisbtCd2  設定値識別ＣＤ
//     */
//    public void setSetteisbtCd2(String newSetteisbtCd2) {
//        setteisbtCd2 = newSetteisbtCd2;
//    }

//    /**
//     * <p>[概 要] 診断グループ識別を取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 診断グループ識別
//     */
//    public String getShindanG() {
//        return shindanG;
//    }
//
//    /**
//     * <p>[概 要] 診断グループ識別を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newShindanG 診断グループ識別
//     */
//    public void setShindanG(String newShindanG) {
//        shindanG = newShindanG;
//    }

    /**
     * <p>[概 要] 装置試験中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置試験中フラグ
     */
    public int getSikenFlg() {
        return sikenFlg;
    }

    /**
     * <p>[概 要] 装置試験中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSikenFlg 装置試験中フラグ
     */
    public void setSikenFlg(int newSikenFlg) {
        sikenFlg = newSikenFlg;
    }

//    /**
//     * <p>[概 要] 敷地CDを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 敷地CD
//     */
//    public String getSikitiCd() {
//        return sikitiCd;
//    }
//
//    /**
//     * <p>[概 要] 敷地CDを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newSikitiCd 敷地CD
//     */
//    public void setSikitiCd(String newSikitiCd) {
//        sikitiCd = newSikitiCd;
//    }

    /**
     * <p>[概 要] しきい値設定値を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return しきい値設定値
     */
    public String getSikiValue() {
        return sikiValue;
    }

    /**
     * <p>[概 要] しきい値設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSikiValue しきい値設定値
     */
    public void setSikiValue(String newSikiValue) {
        sikiValue = newSikiValue;
    }

//    /**
//     * <p>[概 要] しきい値設定値を取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return しきい値設定値
//     */
//    public String getSikiValue2() {
//        return sikiValue2;
//    }
//
//    /**
//     * <p>[概 要] しきい値設定値を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newSikiValue2 しきい値設定値
//     */
//    public void setSikiValue2(String newSikiValue2) {
//        sikiValue2 = newSikiValue2;
//    }

    /**
     * <p>[概 要] 新設中試験モードフラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新設中試験モードフラグ
     */
    public int getSinsetuFlg() {
        return sinsetuFlg;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSinsetuFlg 新設中試験モードフラグ
     */
    public void setSinsetuFlg(int newSinsetuFlg) {
        sinsetuFlg = newSinsetuFlg;
    }

    /**
     * <p>[概 要] 資産管理事業部ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業部ＣＤ
     */
    public int getSisnjgbuCd() {
        return sisnjgbuCd;
    }

    /**
     * <p>[概 要] 資産管理事業部ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgbuCd 資産管理事業部ＣＤ
     */
    public void setSisnjgbuCd(int newSisnjgbuCd) {
        sisnjgbuCd = newSisnjgbuCd;
    }

    /**
     * <p>[概 要] 資産管理事業本部ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業本部ＣＤ
     */
    public int getSisnjghbCd() {
        return sisnjghbCd;
    }

    /**
     * <p>[概 要] 資産管理事業本部ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjghbCd 資産管理事業本部ＣＤ
     */
    public void setSisnjghbCd(int newSisnjghbCd) {
        sisnjghbCd = newSisnjghbCd;
    }

    /**
     * <p>[概 要] 資産管理事業所ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所ＣＤ
     */
    public int getSisnjgshCd() {
        return sisnjgshCd;
    }

    /**
     * <p>[概 要] 資産管理事業所ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgshCd 資産管理事業所ＣＤ
     */
    public void setSisnjgshCd(int newSisnjgshCd) {
        sisnjgshCd = newSisnjgshCd;
    }

    /**
     * <p>[概 要] 資産管理事業所履歴ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所履歴ＩＤ
     */
    public long getSisnjgshRid() {
        return sisnjgshRid;
    }

    /**
     * <p>[概 要] 資産管理事業所履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgshRid 資産管理事業所履歴ＩＤ
     */
    public void setSisnjgshRid(long newSisnjgshRid) {
        sisnjgshRid = newSisnjgshRid;
    }

    /**
     * <p>[概 要] 資産管理会社履歴ＩＤ（ビル）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社履歴ＩＤ（ビル）
     */
    public long getSisnkaiBkRid() {
        return sisnkaiBkRid;
    }

    /**
     * <p>[概 要] 資産管理会社履歴ＩＤ（ビル）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiBkRid 資産管理会社履歴ＩＤ（ビル）
     */
    public void setSisnkaiBkRid(long newSisnkaiBkRid) {
        sisnkaiBkRid = newSisnkaiBkRid;
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤ（装置）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社ＣＤ（装置）
     */
    public int getSisnkaiSoCd() {
        return sisnkaiSoCd;
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤ（装置）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiSoCd 資産管理会社ＣＤ（装置）
     */
    public void setSisnkaiSoCd(int newSisnkaiSoCd) {
        sisnkaiSoCd = newSisnkaiSoCd;
    }

    /**
     * <p>[概 要] 資産管理会社履歴ＩＤ（装置）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社履歴ＩＤ（装置）
     */
    public long getSisnkaiSoRid() {
        return sisnkaiSoRid;
    }

    /**
     * <p>[概 要] 資産管理会社履歴ＩＤ（装置）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiSoRid 資産管理会社履歴ＩＤ（装置）
     */
    public void setSisnkaiSoRid(long newSisnkaiSoRid) {
        sisnkaiSoRid = newSisnkaiSoRid;
    }

    /**
     * <p>[概 要] ブロック支店ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店ＣＤ
     */
    public int getSitenCd() {
        return sitenCd;
    }

    /**
     * <p>[概 要] ブロック支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenCd ブロック支店ＣＤ
     */
    public void setSitenCd(int newSitenCd) {
        sitenCd = newSitenCd;
    }

    /**
     * <p>[概 要] ブロック支店履歴ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店履歴ＩＤ
     */
    public long getSitenRid() {
        return sitenRid;
    }

    /**
     * <p>[概 要] ブロック支店履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenRid ブロック支店履歴ＩＤ
     */
    public void setSitenRid(long newSitenRid) {
        sitenRid = newSitenRid;
    }

    /**
     * <p>[概 要] 監視装置ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ＩＤ
     */
    public String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 監視装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ＩＤ
     */
    public void setSotiId(String newSotiId) {
        sotiId = newSotiId;
    }

    /**
     * <p>[概 要] 監視装置ＩＤ（計測値）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ＩＤ（計測値）
     */
    public String getSotiIdKeisoku() {
        return sotiIdKeisoku;
    }

    /**
     * <p>[概 要] 監視装置ＩＤ（計測値）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiIdKeisoku 監視装置ＩＤ（計測値）
     */
    public void setSotiIdKeisoku(String newSotiIdKeisoku) {
        sotiIdKeisoku = newSotiIdKeisoku;
    }

//    /**
//     * <p>[概 要] 電文種別を取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 電文種別
//     */
//    public String getSyubetu1() {
//        return syubetu1;
//    }
//
//    /**
//     * <p>[概 要] 電文種別を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newSyubetu1 電文種別
//     */
//    public void setSyubetu1(String newSyubetu1) {
//        syubetu1 = newSyubetu1;
//    }

//    /**
//     * <p>[概 要] 対応中フラグを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 対応中フラグ
//     */
//    public String getTaiocyuflg() {
//        return taiocyuflg;
//    }
//
//    /**
//     * <p>[概 要] 対応中フラグを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newTaiocyuflg 対応中フラグ
//     */
//    public void setTaiocyuflg(String newTaiocyuflg) {
//        taiocyuflg = newTaiocyuflg;
//    }

    /**
     * <p>[概 要] 対応分類ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類ＣＤ
     */
    public int getTaioubunruiCd() {
        return taioubunruiCd;
    }

    /**
     * <p>[概 要] 対応分類ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiCd 対応分類ＣＤ
     */
    public void setTaioubunruiCd(int newTaioubunruiCd) {
        taioubunruiCd = newTaioubunruiCd;
    }

    /**
     * <p>[概 要] 対応分類名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類名称
     */
    public String getTaioubunruiNm() {
        return taioubunruiNm;
    }

    /**
     * <p>[概 要] 対応分類名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiNm 対応分類名称
     */
    public void setTaioubunruiNm(String newTaioubunruiNm) {
        taioubunruiNm = newTaioubunruiNm;
    }

    /**
     * <p>[概 要] 停電マスク中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電マスク中フラグ
     */
    public int getTidenmskcFlg() {
        return tidenmskcFlg;
    }

    /**
     * <p>[概 要] 停電マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTidenmskcFlg 停電マスク中フラグ
     */
    public void setTidenmskcFlg(int newTidenmskcFlg) {
        tidenmskcFlg = newTidenmskcFlg;
    }

    /**
     * <p>[概 要] 停電マスクフラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電マスクフラグ
     */
    public int getTidenmskFlg() {
        return tidenmskFlg;
    }

    /**
     * <p>[概 要] 停電マスクフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTidenmskFlg 停電マスクフラグ
     */
    public void setTidenmskFlg(int newTidenmskFlg) {
        tidenmskFlg = newTidenmskFlg;
    }

    /**
     * <p>[概 要] 地気端子種別ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 地気端子種別ＣＤ
     */
    public int getTikitansisbtCd() {
        return tikitansisbtCd;
    }

    /**
     * <p>[概 要] 地気端子種別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTikitansisbtCd 地気端子種別ＣＤ
     */
    public void setTikitansisbtCd(int newTikitansisbtCd) {
        tikitansisbtCd = newTikitansisbtCd;
    }

    /**
     * <p>[概 要] 時計情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時計情報
     */
    public Timestamp getTime() {
        return time;
    }

    /**
     * <p>[概 要] 時計情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTime 時計情報
     */
    public void setTime(Timestamp newTime) {
        time = newTime;
    }

//    /**
//     * <p>[概 要] 時間しきい値設定値識別ＣＤを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 時間しきい値設定値識別ＣＤ
//     */
//    public String getTimeThrhldSetupDistingCd() {
//        return timeThrhldSetupDistingCd;
//    }
//
//    /**
//     * <p>[概 要] 時間しきい値設定値識別ＣＤを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newTimeThrhldSetupDistingCd 時間しきい値設定値識別ＣＤ
//     */
//    public void setTimeThrhldSetupDistingCd(String newTimeThrhldSetupDistingCd) {
//        timeThrhldSetupDistingCd = newTimeThrhldSetupDistingCd;
//    }

    /**
     * <p>[概 要] 時間しきい値１設定値を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値１設定値
     */
    public int getTm1Value() {
        return tm1Value;
    }

    /**
     * <p>[概 要] 時間しきい値１設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm1Value 時間しきい値１設定値
     */
    public void setTm1Value(int newTm1Value) {
        tm1Value = newTm1Value;
    }

    /**
     * <p>[概 要] 時間しきい値２設定値を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値２設定値
     */
    public int getTm2Value() {
        return tm2Value;
    }

    /**
     * <p>[概 要] 時間しきい値２設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm2Value 時間しきい値２設定値
     */
    public void setTm2Value(int newTm2Value) {
        tm2Value = newTm2Value;
    }

    /**
     * <p>[概 要] 通信異常マスク中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通信異常マスク中フラグ
     */
    public int getTushincFlg() {
        return tushincFlg;
    }

    /**
     * <p>[概 要] 通信異常マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTushincFlg 通信異常マスク中フラグ
     */
    public void setTushincFlg(int newTushincFlg) {
        tushincFlg = newTushincFlg;
    }

    /**
     * <p>[概 要] ユニット数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユニット数
     */
    public int getUnitSu() {
        return unitSu;
    }

    /**
     * <p>[概 要] ユニット数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUnitSu ユニット数
     */
    public void setUnitSu(int newUnitSu) {
        unitSu = newUnitSu;
    }

    /**
     * <p>[概 要] 情報転送装置ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置ＩＤ
     */
    public String getXferId() {
        return xferId;
    }

    /**
     * <p>[概 要] 情報転送装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXferId 情報転送装置ＩＤ
     */
    public void setXferId(String newXferId) {
        xferId = newXferId;
    }

//    /**
//     * <p>[概 要] 抑止解除種別ＣＤを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 抑止解除種別ＣＤ
//     */
//    public String getYokukaisbtCd() {
//        return yokukaisbtCd;
//    }
//
//    /**
//     * <p>[概 要] 抑止解除種別ＣＤを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newYokukaisbtCd 抑止解除種別ＣＤ
//     */
//    public void setYokukaisbtCd(String newYokukaisbtCd) {
//        yokukaisbtCd = newYokukaisbtCd;
//    }

//    /**
//     * <p>[概 要] 抑止解除日時を取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 抑止解除日時
//     */
//    public String getYokusikaijoTime() {
//        return yokusikaijoTime;
//    }
//
//    /**
//     * <p>[概 要] 抑止解除日時を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newYokusikaijoTime 抑止解除日時
//     */
//    public void setYokusikaijoTime(String newYokusikaijoTime) {
//        yokusikaijoTime = newYokusikaijoTime;
//    }

    /**
     * <p>[概 要] 対応基本IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応基本ID
     */
    public long getTaiouId() {
        return taiouId;
    }

    /**
     * <p>[概 要] 対応基本IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouId 対応基本ID
     */
    public void setTaiouId(long newTaiouId) {
        taiouId = newTaiouId;
    }

    /**
     * <p>[概 要] 計測情報(リスト)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測情報(リスト)
     */
    public ArrayList getListKeisoku() {
        return listKeisoku;
    }

    /**
     * <p>[概 要] 計測情報(リスト)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newListKeisoku 計測情報(リスト)
     */
    public void setListKeisoku(ArrayList newListKeisoku) {
        listKeisoku = newListKeisoku;
    }

    /**
     * <p>[概 要] 計測情報(リスト)を追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMeasValAlarmInfoBO 計測情報
     */
    public void addListKeisoku(MeasValAlarmInfoBO newMeasValAlarmInfoBO) {
        listKeisoku.add(newMeasValAlarmInfoBO);
    }

    /**
     * <p>[概 要] SNMP判定値を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SNMP判定値
     */
    public boolean getSnmpFlg() {
        return snmpFlg;
    }

    /**
     * <p>[概 要] SNMP判定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSnmpFlg SNMP判定値
     */
    public void setSnmpFlg(boolean newSnmpFlg) {
        snmpFlg = newSnmpFlg;
    }

    /**
     * <p>[概 要] 対応優先ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応優先ＣＤ
     */
    public int getTaiouYusenCd() {
        return taiouYusenCd;
    }

    /**
     * <p>[概 要] 対応優先ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouYusenCd 対応優先ＣＤ
     */
    public void setTaiouYusenCd(int newTaiouYusenCd) {
        taiouYusenCd = newTaiouYusenCd;
    }

    //CWK2-0030PT2 削除開始
    ///**
    // * <p>[概 要] 情報区分ＣＤを取得します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @return 情報区分ＣＤ
    // */
    //public int getJohoKbnCd() {
    //    return johoKbnCd;
    //}
    //
    ///**
    // * <p>[概 要] 情報区分ＣＤを設定します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param newJohoKbnCd 情報区分ＣＤ
    // */
    //public void setJohoKbnCd(int newJohoKbnCd) {
    //    johoKbnCd = newJohoKbnCd;
    //}
    //
    ///**
    // * <p>[概 要] ビル名称を取得します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @return ビル名称
    // */
    //public String getBillNm() {
    //    return billNm;
    //}
    //
    ///**
    // * <p>[概 要] ビル名称を設定します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param newBillNm ビル名称
    // */
    //public void setBillNm(String newBillNm) {
    //    billNm = newBillNm;
    //}
    //
    ///**
    // * <p>[概 要] 対応装置名称を取得します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @return 対応装置名称
    // */
    //public String getTaiouSotNm() {
    //    return taiouSotNm;
    //}
    //
    ///**
    // * <p>[概 要] 対応装置名称を設定します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param newTaiouSotNm 対応装置名称
    // */
    //public void setTaiouSotNm(String newTaiouSotNm) {
    //    taiouSotNm = newTaiouSotNm;
    //}
    //
    ///**
    // * <p>[概 要] 監視装置名称を取得します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @return 監視装置名称
    // */
    //public String getSotNm2() {
    //    return sotNm2;
    //}
    //
    ///**
    // * <p>[概 要] 監視装置名称を設定します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param newSotNm2 監視装置名称
    // */
    //public void setSotNm2(String newSotNm2) {
    //    sotNm2 = newSotNm2;
    //}
    //
    ///**
    // * <p>[概 要] 号器を取得します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @return 号器
    // */
    //public int getGoki() {
    //    return goki;
    //}
    //
    ///**
    // * <p>[概 要] 号器を設定します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param newGoki 号器
    // */
    //public void setGoki(int newGoki) {
    //    goki = newGoki;
    //}
    //
    ///**
    // * <p>[概 要] 資産管理会社名称を取得します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @return 資産管理会社名称
    // */
    //public String getSisnkaiTaNm() {
    //    return sisnkaiTaNm;
    //}
    //
    ///**
    // * <p>[概 要] 資産管理会社名称を設定します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param newSisnkaiTaNm 資産管理会社名称
    // */
    //public void setSisnkaiTaNm(String newSisnkaiTaNm) {
    //    sisnkaiTaNm = newSisnkaiTaNm;
    //}
    //
    ///**
    // * <p>[概 要] 資産管理事業所名称を取得します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @return 資産管理事業所名称
    // */
    //public String getSisnjgshNm() {
    //    return sisnjgshNm;
    //}
    //
    ///**
    // * <p>[概 要] 資産管理事業所名称を設定します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param newSisnjgshNm 資産管理事業所名称
    // */
    //public void setSisnjgshNm(String newSisnjgshNm) {
    //    sisnjgshNm = newSisnjgshNm;
    //}
    //CWK2-0030PT2 削除終了

    /**
     * <p>[概 要] エラー内容(排他)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エラー内容(排他)
     */
    public boolean getErrorNaiyoLock() {
        return errorNaiyoLock;
    }

    /**
     * <p>[概 要] エラー内容(排他)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newErrorNaiyoLock エラー内容(排他)
     */
    public void setErrorNaiyoLock(boolean newErrorNaiyoLock) {
        errorNaiyoLock = newErrorNaiyoLock;
    }
//  CWK2-0018SP 追加終了
//  CWK2-0171SI4 追加開始
    /**
     * <p>[概 要] 警報分析結果フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報分析結果フラグ
     */
    public boolean getAlarmAnalyzeFlg() {
        return alarmAnalyzeFlg;
    }

    /**
     * <p>[概 要] 警報分析結果フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmAnalyzeFlg 警報分析結果フラグ
     */
    public void setAlarmAnalyzeFlg(boolean newAlarmAnalyzeFlg) {
        alarmAnalyzeFlg = newAlarmAnalyzeFlg;
    }
//  CWK2-0171SI4 追加終了
//  CWK2-0018SP 追加開始
    /**
     * <p>[概 要] トランザクションポイント（配信先）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return トランザクションポイント（配信先）
     */
    public int getTranPointPublish() {
        return tranPointPublish;
    }

    /**
     * <p>[概 要] トランザクションポイント（配信先）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTranPointPublish トランザクションポイント（配信先）
     */
    public void setTranPointPublish(int newTranPointPublish) {
        tranPointPublish = newTranPointPublish;
    }

    /**
     * <p>[概 要] トランザクションポイント（配信処理）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return トランザクションポイント（配信処理）
     */
    public int getTranPointPublishFunc() {
        return tranPointPublishFunc;
    }

    /**
     * <p>[概 要] トランザクションポイント（配信処理）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTranPointPublishFunc トランザクションポイント（配信処理）
     */
    public void setTranPointPublishFunc(int newTranPointPublishFunc) {
        tranPointPublishFunc = newTranPointPublishFunc;
    }

    /**
     * <p>[概 要] 配信先リストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 配信先リスト
     */
    public ArrayList getPublishDataList() {
        return publishDataList;
    }

    /**
     * <p>[概 要] 配信先リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPublishDataList 配信先リスト
     */
    public void setPublishDataList(ArrayList newPublishDataList) {
        publishDataList = newPublishDataList;
    }

    /**
     * <p>[概 要] 配信区分リストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 配信区分リスト
     */
    public ArrayList getPublishKbnList() {
        return publishKbnList;
    }

    /**
     * <p>[概 要] 配信区分リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPublishKbnList 配信区分リスト
     */
    public void setPublishKbnList(ArrayList newPublishKbnList) {
        publishKbnList = newPublishKbnList;
    }

    /**
     * <p>[概 要] 配信結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 配信結果
     */
    public int getPublishResult() {
        return publishResult;
    }

    /**
     * <p>[概 要] 配信結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPublishResult 配信結果
     */
    public void setPublishResult(int newPublishResult) {
        publishResult = newPublishResult;
    }

    /**
     * <p>[概 要] 連絡・情報配信履歴ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 連絡先は複数存在するため<br>
     *            最終取得の連絡・情報配信履歴ＩＤを保持します。</p>
     * @return 連絡・情報配信履歴ＩＤ
     */
    public String getRenHaisnSId() {
        return renHaisnSId;
    }

    /**
     * <p>[概 要] 連絡・情報配信履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 連絡先は複数存在するため<br>
     *            最終取得の連絡・情報配信履歴ＩＤを保持します。</p>
     * @param newRenHaisnSId 連絡・情報配信履歴ＩＤ
     */
    public void setRenHaisnSId(String newRenHaisnSId) {
        renHaisnSId = newRenHaisnSId;
    }
//  CWK2-0018SP 追加開始

    //CWK2-0030PT2 追加開始
    /**
     * <p>[概 要] 対応登録情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応登録情報
     */
    public SupportEntryInfoBO getSupportEntryInfo() {
        return supportEntryInfo;
    }

    /**
     * <p>[概 要] 対応登録情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSupportEntryInfo 対応登録情報
     */
    public void setSupportEntryInfo(SupportEntryInfoBO newSupportEntryInfo) {
        supportEntryInfo = newSupportEntryInfo;
    }
    //CWK2-0030PT2 追加終了

    //CWK2-0161SP 追加開始
    /**
     * <p>[概 要] 対応基本ＩＤ（採番値）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応基本ＩＤ（採番値）
     */
    public long getTaiouIdTmp() {
        return taiouIdTmp;
    }

    /**
     * <p>[概 要] 対応基本ＩＤ（採番値）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouIdTmp 対応基本ＩＤ（採番値）
     */
    public void setTaiouIdTmp(long newTaiouIdTmp) {
        taiouIdTmp = newTaiouIdTmp;
    }
    //CWK2-0161SP 追加終了

//  CWK2-0018SP 修正開始
    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {
        StringBuffer sb = new StringBuffer("");

        sb.append(super.toString());
        sb.append(", time = ");
        sb.append(time);
//        sb.append(", sikitiCd = ");
//        sb.append(sikitiCd);
//        sb.append(", alarmInfoNum = ");
//        sb.append(alarmInfoNum);
//        sb.append(", syubetu1 = ");
//        sb.append(syubetu1);
        sb.append(", heHuFlg = ");
        sb.append(heHuFlg);
        sb.append(", chikiId = ");
        sb.append(chikiId);
        sb.append(", keisokuId = ");
        sb.append(keisokuId);
        sb.append(", keihouCd = ");
        sb.append(keihouCd);
        sb.append(", keihouNm = ");
        sb.append(keihouNm);
        sb.append(", keihousbtCd = ");
        sb.append(keihousbtCd);
        sb.append(", keihousbtNm = ");
        sb.append(keihousbtNm);
        sb.append(", keihodtSbt = ");
        sb.append(keihodtSbt);
        sb.append(", keihoSibtCd = ");
        sb.append(keihoSibtCd);
        sb.append(", keihoSistCd = ");
        sb.append(keihoSistCd);
        sb.append(", tikitansisbtCd = ");
        sb.append(tikitansisbtCd);
        sb.append(", taioubunruiCd = ");
        sb.append(taioubunruiCd);
        sb.append(", taioubunruiNm = ");
        sb.append(taioubunruiNm);
        sb.append(", tidenmskFlg = ");
        sb.append(tidenmskFlg);
        sb.append(", keihoMskFlg = ");
        sb.append(keihoMskFlg);
        sb.append(", autoDelivFlg = ");
        sb.append(autoDelivFlg);
        sb.append(", autoTaioFlg = ");
        sb.append(autoTaioFlg);
        sb.append(", macroFlg = ");
        sb.append(macroFlg);
        sb.append(", mbFlg = ");
        sb.append(mbFlg);
        sb.append(", tm1Value = ");
        sb.append(tm1Value);
        sb.append(", tm2Value = ");
        sb.append(tm2Value);
//        sb.append(", timeThrhldSetupDistingCd = ");
//        sb.append(timeThrhldSetupDistingCd);
        sb.append(", procSvre = ");
        sb.append(procSvre);
        sb.append(", errCd = ");
        sb.append(errCd);
        sb.append(", centerDivId = ");
        sb.append(centerDivId);
        sb.append(", xferId = ");
        sb.append(xferId);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", billRid = ");
        sb.append(billRid);
        sb.append(", blbankCd = ");
        sb.append(blbankCd);
        sb.append(", sisnkaiBkRid = ");
        sb.append(sisnkaiBkRid);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", ksouchiRid = ");
        sb.append(ksouchiRid);
        sb.append(", sitenCd = ");
        sb.append(sitenCd);
        sb.append(", sitenRid = ");
        sb.append(sitenRid);
        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);
        sb.append(", eigyoRid = ");
        sb.append(eigyoRid);
        sb.append(", scCd = ");
        sb.append(scCd);
        sb.append(", scRid = ");
        sb.append(scRid);
        sb.append(", floorCd = ");
        sb.append(floorCd);
        sb.append(", floorNm = ");
        sb.append(floorNm);
        sb.append(", sisnkaiSoCd = ");
        sb.append(sisnkaiSoCd);
        sb.append(", sisnkaiSoRid = ");
        sb.append(sisnkaiSoRid);
        sb.append(", sisnjghbCd = ");
        sb.append(sisnjghbCd);
        sb.append(", sisnjgbuCd = ");
        sb.append(sisnjgbuCd);
        sb.append(", sisnjgshCd = ");
        sb.append(sisnjgshCd);
        sb.append(", sisnjgshRid = ");
        sb.append(sisnjgshRid);
        sb.append(", sinsetuFlg = ");
        sb.append(sinsetuFlg);
        sb.append(", unitSu = ");
        sb.append(unitSu);
        sb.append(", keisokutansisbtCd = ");
        sb.append(keisokutansisbtCd);
        sb.append(", keisokutaniCd = ");
        sb.append(keisokutaniCd);
        sb.append(", keisokutaniNm = ");
        sb.append(keisokutaniNm);
        sb.append(", kyokusei = ");
        sb.append(kyokusei);
        sb.append(", keisoku = ");
        sb.append(keisoku);
        sb.append(", keisokuErrCd = ");
        sb.append(keisokuErrCd);
        sb.append(", setteisbtCd = ");
        sb.append(setteisbtCd);
        sb.append(", sikiValue = ");
        sb.append(sikiValue);
        sb.append(", keihoId = ");
        sb.append(keihoId);
        sb.append(", hAKeihoId = ");
        sb.append(hAKeihoId);
        sb.append(", genRestFlgHchkAfter = ");
        sb.append(genRestFlgHchkAfter);
        sb.append(", tidenmskcFlg = ");
        sb.append(tidenmskcFlg);
        sb.append(", keihoMskcFlg = ");
        sb.append(keihoMskcFlg);
        sb.append(", bkeiFlg = ");
        sb.append(bkeiFlg);
        sb.append(", resikenFlg = ");
        sb.append(resikenFlg);
        sb.append(", sikenFlg = ");
        sb.append(sikenFlg);
        sb.append(", ensikenFlg = ");
        sb.append(ensikenFlg);
        sb.append(", tushincFlg = ");
        sb.append(tushincFlg);
        sb.append(", houdenFlg = ");
        sb.append(houdenFlg);
//        sb.append(", miKakugamenFlg = ");
//        sb.append(miKakugamenFlg);
//        sb.append(", taiocyuflg = ");
//        sb.append(taiocyuflg);
//        sb.append(", yokukaisbtCd = ");
//        sb.append(yokukaisbtCd);
//        sb.append(", yokusikaijoTime = ");
//        sb.append(yokusikaijoTime);
        sb.append(", kyoyuFlg = ");
        sb.append(kyoyuFlg);
//        sb.append(", shindanG = ");
//        sb.append(shindanG);
        sb.append(", keisokuGid = ");
        sb.append(keisokuGid);
//        sb.append(", kesokuInfoNum = ");
//        sb.append(kesokuInfoNum);
        sb.append(", sotiIdKeisoku = ");
        sb.append(sotiIdKeisoku);
//        sb.append(", keisokuCd = ");
//        sb.append(keisokuCd);
//        sb.append(", keisokuNm2 = ");
//        sb.append(keisokuNm2);
//        sb.append(", keisokutansisbtCd2 = ");
//        sb.append(keisokutansisbtCd2);
//        sb.append(", kyokusei2 = ");
//        sb.append(kyokusei2);
//        sb.append(", keisoku2 = ");
//        sb.append(keisoku2);
//        sb.append(", keisokuErrCd2 = ");
//        sb.append(keisokuErrCd2);
//        sb.append(", setteisbtCd2 = ");
//        sb.append(setteisbtCd2);
//        sb.append(", sikiValue2 = ");
//        sb.append(sikiValue2);
        sb.append(", alarmAnalyzeFlg = ");
        sb.append(alarmAnalyzeFlg);
        sb.append(", tranPointPublish = ");
        sb.append(tranPointPublish);
        sb.append(", tranPointPublishFunc = ");
        sb.append(tranPointPublishFunc);
        sb.append(", publishDataList = ");
        sb.append(publishDataList);
        sb.append(", publishKbnList = ");
        sb.append(publishKbnList);
        sb.append(", publishResult = ");
        sb.append(publishResult);
        sb.append(", renHaisnSId = ");
        sb.append(renHaisnSId);
        //CWK2-0030PT2 追加開始
        sb.append(", supportEntryInfo = {");
        sb.append(supportEntryInfo).append("}");
        //CWK2-0030PT2 追加終了

        return sb.toString();
    }
//  CWK2-0018SP 修正終了

}

/*
 * $Log: EditInfoAlarmBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
