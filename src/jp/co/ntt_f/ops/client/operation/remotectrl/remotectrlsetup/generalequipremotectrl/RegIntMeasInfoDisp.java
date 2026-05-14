package jp.co.ntt_f.ops.client.operation.remotectrl.remotectrlsetup.generalequipremotectrl;

import java.awt.Color;
import java.math.BigDecimal;
import java.util.HashMap;
//CWK2-0227PT2 追加開始
import java.util.List;
//CWK2-0227PT2 追加終了
import javax.swing.JLabel;
// IV-V1-2-1 追加行
import javax.swing.border.BevelBorder;
// IV-V1-2-1 削除行
//import com.klg.jclass.table.JCTableEnum;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
// IV-V1-2-1 変更開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRowGroup;
// IV-V1-2-1 変更終了
// IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.MyBevelBorder;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.common.constants.KeihoDtSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeisokuErrCdConstants;
import jp.co.ntt_f.ops.common.constants.KeisokuTansiSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.SetteiJyotaisbtCdConstants;
import jp.co.ntt_f.ops.common.constants.SotiIfCdConstants;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.BillEquipRelInfo;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.GenDuringAlarmInfo;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.IReplyScrInitInfoGetParamBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.RegIntMeasResultInfo;


/**
 * <p>[概 要] 定間隔計測情報の表示処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/03/31 CWK2-0018SI4 対応</p>
 * <p>[履 歴] 2006/04/11 CWK2-0012SP 対応</p>
 * <p>[履 歴] 2006/05/12 CWK2-0119FC 対応</p>
 * <p>[履 歴] 2006/06/19 CWK2-0184PT2 対応</p>
 * <p>[履 歴] 2006/06/29 CWK2-0227PT2 対応</p>
 * <p>[履 歴] 2007/01/30 v2_2-15,28 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 * @author 2006/03/31 伊藤正顕 CWK2-0018 SI4 故障改修
 * @author 2006/04/11 伊藤正顕 CWK2-0012 SP 故障改修
 * @author 2006/05/12 梅崎聡 CWK2-0119 FC 故障改修
 * @author 2006/06/19 伊藤正顕 CWK2-0184 PT2 故障改修
 * @author 2006/06/29 伊藤正顕 CWK2-0227 PT2 故障改修
 * @author 2007/01/30 服部 俊平 v2_2-15,28 変更
 */
final class RegIntMeasInfoDisp {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasInfoDisp.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 遠隔制御装置実施テーブルのカラム数です。
     */
    static final int SEIGYOEQUIPEXECUTETABLE_COLUMN_SIZE = 1;

    /**
     * CSV出力用マップキー(警報発生日時)です。
     */
    static final String CSVMAPKEY_KHATUDT = "KHATUDT";

    /**
     * CSV出力用マップキー(警報種別)です。
     */
    static final String CSVMAPKEY_KEIHOSBTNM = "KEIHOSBTNM";

    /**
     * CSV出力用マップキー(警報内容)です。
     */
    static final String CSVMAPKEY_KEIHOUNM = "KEIHOUNM";

    /**
     * CSV出力用マップキー(対応分類)です。
     */
    static final String CSVMAPKEY_TAIOUBUNRUINM = "TAIOUBUNRUINM";

    /**
     * CSV出力用マップキー(共有フラグ)です。
     */
    static final String CSVMAPKEY_COMMONALARMVAL = "COMMONALARMVAL";

    /**
     * CSV出力用マップキー(計測値名称)です。
     */
    static final String CSVMAPKEY_KEISOKUNM = "KEISOKUNM";

    /**
     * CSV出力用マップキー(計測値)です。
     */
    static final String CSVMAPKEY_KEISOKU = "KEISOKU";

    /**
     * CSV出力用マップキー(検出値/設定値)です。
     */
    static final String CSVMAPKEY_SETTEIVAL = "SETTEIVAL";

    /**
     * CSV出力用マップキー(ENG運転可能時間)です。
     */
    static final String CSVMAPKEY_ENGUNTENTM = "ENGUNTENTM";

    /**
     * CSV出力用マップキー(蓄電池放電残時間)です。
     */
    static final String CSVMAPKEY_BATTREMAINTM = "BATTREMAINTM";

    /**
     * CSV出力用マップキー(蓄電池名称)です。
     */
    static final String CSVMAPKEY_STRGBATTNM = "STRGBATTNM";

    /**
     * CSV出力用改行コードです。
     */
    static final String CSV_NEWLINECODE = "\r\n";

    /**
     * 全角スペースです。
     */
    static final String SPACE_ZEN = "　";

    /**
     * 半角スペースです。
     */
    static final String SPACE_HAN = " ";

    /**
     * 全角スラッシュです。
     */
    static final String SLASH_ZEN = "／";

    /**
     * 半角スラッシュです。
     */
    static final String SLASH_HAN = "/";

    /**
     * 全角ハイフンです。
     */
    static final String HYPHEN_ZEN = "－";

    /**
     * 半角ハイフンです。
     */
    static final String HYPHEN_HAN = "-";

    /**
     * 左括弧です。
     */
    static final String LEFT_KAKKO = "(";

    /**
     * 右括弧です。
     */
    static final String RIGHT_KAKKO = ")";

    /**
     * 半角ピリオドです。
     */
    static final String PERIOD_HAN = ".";

    /**
     * 全角ピリオドです。
     */
    static final String PERIOD_ZEN = "．";

    /**
     * 3点リーダです。
     */
    static final String THREE_DOT_LEADER = "…";

    /**
     * コロンです。
     */
    static final String COLON = ":";

    /**
     * ゼロです。
     */
    static final String ZERO = "0";

    /**
     * ブレイクタグです。
     */
    static final String BREAK_TAG = "<br>";

    /**
     * 文字列("時間")です。
     */
    static final String STR_JIKAN = "時間";

    /**
     * 文字列("分")です。
     */
    static final String STR_HUN = "分";

    /**
     * マルです。
     */
    static final String MARU = "○";

    /**
     * バツです。
     */
    static final String BATU = "×";

    /**
     * クエスチョンです。
     */
    static final String QUESTION = "？";

    //v2_2-15 追加開始
    /**
     * ゼロです。
     */
    static final char CHAR_ZERO = '0';

    /**
     * 半角スペースです。
     */
    static final char CHAR_SPACE_HAN = ' ';
    //v2_2-15 追加終了


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private RegIntMeasInfoDisp() {

    }


    /**
     * <p>[概 要] 計測値をフォーマットします。</p>
     * <p>[詳 細] formatType に基づき計測値をフォーマットします。</p>
     * <p>[備 考] 1:数値(4.3), 2:数値(8桁), 3:時間出力1 </p>
     * @param formatType フォーマットタイプ
     * @param kyokusei 極性
     * @param value 計測値(フォーマット前)
     * @return 計測値(フォーマット後)
     */
    private static String toFormatKeisokuVal(int formatType, String kyokusei, BigDecimal value) {

        String keisokuVal = null;

        if (value == null) {
            return "－";
        }

        if (formatType == 1) {
            // 数値(4.3)編集

            keisokuVal = value.toString();
            int keisokuValLength = keisokuVal.length();
            int keisokuValDecimalPoint = keisokuVal.lastIndexOf(PERIOD_HAN);
            if (keisokuValDecimalPoint > 0) {
                int decimalLength = keisokuValLength - keisokuValDecimalPoint;
                if (decimalLength > 4) {
                    keisokuVal = keisokuVal.substring(0, keisokuValDecimalPoint + 4);
                } else if (decimalLength < 4) {
                    keisokuVal = StringUtil.rightPadding(keisokuVal, ZERO, keisokuValDecimalPoint + 4);
                }
            } else {
                keisokuVal = keisokuVal + PERIOD_HAN;
                keisokuVal = StringUtil.rightPadding(keisokuVal, ZERO, keisokuValLength + 4);
            }
            keisokuVal = kyokusei + keisokuVal;
        } else if (formatType == 2) {
            // 数値(8桁)編集

            keisokuVal = kyokusei + value.toString();
            if (keisokuVal.length() > 8) {
                keisokuVal = keisokuVal.substring(0, 8);
            }
        } else if (formatType == 3) {
            // 時間出力1編集

            int hours = (value.intValue()) / 60;
            int mimutes = (value.intValue()) % 60;
            keisokuVal = Integer.toString(hours)
                              + COLON
                              + StringUtil.leftPadding(Integer.toString(mimutes), ZERO, 2);
            keisokuVal = kyokusei + keisokuVal;
        // CWK2-0119 FC 削除開始
//      } else if (formatType == 4) {
//          // 時間出力2編集
//
//          keisokuVal = value.toString();
//          int keisokuValDecimalPoint = keisokuVal.lastIndexOf(PERIOD_HAN);
//          if (keisokuValDecimalPoint > 0) {
//              keisokuVal = StringUtil.replace(keisokuVal, PERIOD_HAN, COLON);
//          } else {
//              keisokuVal = keisokuVal.toString()
//                         + COLON
//                         + ZERO
//                         + ZERO;
//          }
//          keisokuVal = kyokusei + keisokuVal;
        // CWK2-0119 FC 削除終了
        } else {
            keisokuVal = kyokusei + value.toString();
        }

        return keisokuVal;
    }


    /**
     * <p>[概 要] 警報情報の表示処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param replyScrInitInfoGetParam 画面初期情報取得応答パラメータ
     * @param genDuringAlarmInfo 発生中警報情報
     * @param seigyoEquipExecuteTable 遠隔制御装置実施テーブル
     * @param remoteCtrlEquipActMap 遠隔制御装置実施マップ
     * @param seigyoEquipExecuteTableList 遠隔制御装置実施リスト
     */
    static void genDuringAlarmInfoDisp(IReplyScrInitInfoGetParamBO replyScrInitInfoGetParam,
                    GenDuringAlarmInfo[] genDuringAlarmInfo,
                    SeigyoEquipExecuteMultiScrollTable seigyoEquipExecuteTable,
                    //CWK2-0227PT2 修正開始
                    //HashMap remoteCtrlEquipActMap) {
                    HashMap remoteCtrlEquipActMap,
                    List seigyoEquipExecuteTableList) {
                    //CWK2-0227PT2 修正終了

        StringBuffer khatuDtBf = new StringBuffer(); // 警報発生日時文字列
        StringBuffer keihoSbtNmBf = new StringBuffer(); // 警報種別文字列
        StringBuffer keihouNmBf = new StringBuffer(); // 警報内容文字列
        StringBuffer taioubunruiNmBf = new StringBuffer(); // 対応分類
        StringBuffer commonAlarmValBf = new StringBuffer(); // 共有フラグ
        StringBuffer setteiValBf = new StringBuffer(); // 検出値/設定値

        BaseCellStyle cellStyle = null; // セルスタイル
        BaseTableRowGroup tableRowGroup = null; // 行グループ
        BaseTableRow tableRow = null; // 行
        int tableRowCount = 0; // テーブル行数

        for (int i = 0; i < genDuringAlarmInfo.length; i++) {

            int rowCount = 1; // 行数
            boolean secondRowFlg = false; // ２行目有無フラグ
            boolean thirdRowFlg = false; // ３行目有無フラグ

            int keihousbtCd = genDuringAlarmInfo[i].getKeihousbtCd(); // 警報種別ＣＤ
            String commonAlarmVal = genDuringAlarmInfo[i].getCommonFlgNm(); // 共有警報編集値
            String taioubunruiNm = genDuringAlarmInfo[i].getTaioubunruiNm(); // 対応分類名称
            if (commonAlarmVal.equals("（共有）") || !taioubunruiNm.equals(HYPHEN_ZEN)) {
                secondRowFlg = true;
                rowCount++;
            }
            int keihoSibtCd = genDuringAlarmInfo[i].getKeihoSibtCd(); // 警報識別ＣＤ
            if (keihoSibtCd == KeihoSibtCdConstants.MEAS_THRESHOLD
                            || keihoSibtCd == KeihoSibtCdConstants.TIME_THRESHOLD) {
                thirdRowFlg = true;
                rowCount++;
            }
            //v2_2-28 追加開始
            int jyotaiSbtCd = genDuringAlarmInfo[i].getSetteiJyotaiSbtCd(); // 設定値状態識別ＣＤ
            String jyotaiSbtNm = genDuringAlarmInfo[i].getSetteiJyotaiSbtNm(); // 設定値状態識別名称
            //v2_2-28 追加終了

            // 行グループを生成
            tableRowGroup = new BaseTableRowGroup(SEIGYOEQUIPEXECUTETABLE_COLUMN_SIZE, rowCount, 0);

            /* ▽▽▽▽ 警報情報１行目 ▽▽▽▽ */
            // 行を生成
            tableRow = new BaseTableRow(SEIGYOEQUIPEXECUTETABLE_COLUMN_SIZE);
            // セルスタイルの取得
            if (!secondRowFlg && !thirdRowFlg) {
                cellStyle = getCellStyle(true, true);
            } else {
                cellStyle = getCellStyle(true, false);
            }
            // 文字色、背景色の設定
            cellStyle.setForeground(getKeihousbtCharClolor(keihousbtCd));
            cellStyle.setBackground(getKeihousbtBackClolor(keihousbtCd));

            String keihoSbtNm = genDuringAlarmInfo[i].getKeihousbtNm(); // 警報種別名称
            keihoSbtNmBf.append(keihoSbtNm); // 警報種別名称(マップ用文字列)
            keihoSbtNm = StringUtil.rightPadding(keihoSbtNm, SPACE_ZEN, 8);

            String keihouNm = genDuringAlarmInfo[i].getKeihouNm(); // 警報内容名称
            keihouNmBf.append(keihouNm); // 警報内容名称(マップ用文字列)
            keihouNm = StringUtil.rightPadding(keihouNm, SPACE_ZEN, 30);

            String khatuDt = genDuringAlarmInfo[i].getKhatuDt(); // 警報発生日時
            khatuDt = toFormatKeihoDate(khatuDt);
            int keihodtSbt = genDuringAlarmInfo[i].getKeihodtSbt(); // 警報日時識別

            // 挿入文字列
            StringBuffer keihoInfoRow1 = new StringBuffer();
            keihoInfoRow1.append(keihoSbtNm);
            keihoInfoRow1.append(SPACE_HAN);
            keihoInfoRow1.append(keihouNm);
            keihoInfoRow1.append(SPACE_HAN);
            if (keihodtSbt == KeihoDtSbtFlgConstants.INIT_INFO) {
                khatuDt = LEFT_KAKKO + khatuDt + RIGHT_KAKKO;
            }
            keihoInfoRow1.append(khatuDt);

            // 警報情報１行目を挿入
            tableRow.setValueAt(keihoInfoRow1.toString(), 0);
            tableRow.setCellStyleAt(cellStyle, 0);
            tableRowGroup.addTableRow(tableRow);

            // 警報発生日時(マップ用文字列)
            khatuDtBf.append(khatuDt);
            /* △△△△ 警報情報１行目 △△△△ */

            /* ▽▽▽▽ 警報情報２行目 ▽▽▽▽ */
            if (secondRowFlg) {
                // 行を生成
                tableRow = new BaseTableRow(SEIGYOEQUIPEXECUTETABLE_COLUMN_SIZE);
                // セルスタイルの取得
                if (!thirdRowFlg) {
                    cellStyle = getCellStyle(false, true);
                } else {
                    cellStyle = getCellStyle(false, false);
                }
                // 文字色、背景色の設定
                cellStyle.setForeground(getKeihousbtCharClolor(keihousbtCd));
                cellStyle.setBackground(getKeihousbtBackClolor(keihousbtCd));

                // 挿入文字列
                StringBuffer keihoInfoRow2 = new StringBuffer();
                keihoInfoRow2.append(commonAlarmVal);
                keihoInfoRow2.append(SPACE_HAN);
                keihoInfoRow2.append(taioubunruiNm);
                // 警報情報２行目を挿入
                tableRow.setValueAt(keihoInfoRow2.toString(), 0);
                tableRow.setCellStyleAt(cellStyle, 0);
                tableRowGroup.addTableRow(tableRow);

                // 対応分類(マップ用文字列)
                taioubunruiNmBf.append(taioubunruiNm);
                // 共有フラグ(マップ用文字列)
                commonAlarmValBf.append(commonAlarmVal);
            }
            /* △△△△ 警報情報２行目 △△△△ */

            /* ▽▽▽▽ 警報情報３行目 ▽▽▽▽ */
            if (thirdRowFlg) {
                // 行を生成
                tableRow = new BaseTableRow(SEIGYOEQUIPEXECUTETABLE_COLUMN_SIZE);
                // セルスタイルの取得
                cellStyle = getCellStyle(false, true);
                // 文字色、背景色の設定
                cellStyle.setForeground(getKeihousbtCharClolor(keihousbtCd));
                cellStyle.setBackground(getKeihousbtBackClolor(keihousbtCd));

                // 画面初期情報取得応答パラメータから設備I/F種別を取得
                int sotiIfCd = NullValueConstants.INT_NULL;
                BillEquipRelInfo billEquipRelInfo = replyScrInitInfoGetParam.getBillEquipRelInfo();
                if (billEquipRelInfo != null) {
                    sotiIfCd = billEquipRelInfo.getSotiIfCdSoti();
                }
                String kyokusei = genDuringAlarmInfo[i].getKyokusei(); // 極性
                kyokusei = StringUtil.toEmptyString(kyokusei);
                String setteisbtNm1 = genDuringAlarmInfo[i].getSetteisbtNm1(); // 設定値識別名称1
                String setteisbtNm2 = genDuringAlarmInfo[i].getSetteisbtNm2(); // 設定値識別名称2
                BigDecimal setteiVal1 = genDuringAlarmInfo[i].getSetteiVal1(); // 設定値1
                BigDecimal setteiVal2 = genDuringAlarmInfo[i].getSetteiVal2(); // 設定値2
                String keisokutaniNm = genDuringAlarmInfo[i].getKeisokutaniNm(); // 計測単位名称
                int keisokuErrCd = genDuringAlarmInfo[i].getKeisokuErrCd(); // 計測値エラーコード
                String keisokuErrNm = genDuringAlarmInfo[i].getKeisokuErrNm(); // 計測値エラー名称
                int keisokutansisbtCd = genDuringAlarmInfo[i].getKeisokutansisbtCd(); // 計測端子種別CD

                // 挿入文字列
                StringBuffer keihoInfoRow3 = new StringBuffer();
                String setteisbtNm = StringUtil.rightPadding((setteisbtNm1 + SLASH_ZEN + setteisbtNm2), SPACE_ZEN, 20);
                keihoInfoRow3.append(SPACE_ZEN);
                keihoInfoRow3.append(SPACE_ZEN);
                keihoInfoRow3.append(SPACE_ZEN);
                keihoInfoRow3.append(SPACE_ZEN);
                keihoInfoRow3.append(SPACE_HAN);
                keihoInfoRow3.append(setteisbtNm);
                keihoInfoRow3.append(SPACE_HAN);

                // 「計測値/設定値」の編集
                StringBuffer tempRowInfo = new StringBuffer();
                if (keihoSibtCd == KeihoSibtCdConstants.MEAS_THRESHOLD) {
                    // 警報識別ＣＤが計測しきい値警報の場合
                    if (keisokuErrCd == KeisokuErrCdConstants.NORMAL) {
                        // 計測値エラーコードが正常の場合
                        if (keisokutansisbtCd == KeisokuTansiSbtCdConstants.GENERAL) {
                            // 一般の計測値の場合
                            if (sotiIfCd == SotiIfCdConstants.SNMP) {
                                // SNMPの場合
                                // 数値(８桁)出力編集
                                String keisokuVal = toFormatKeisokuVal(2, kyokusei, setteiVal1);
                                //v2_2-28 変更開始
                                //String setteiVal = toFormatKeisokuVal(2, kyokusei, setteiVal2);
                                String setteiVal = null;
                                if (jyotaiSbtCd == SetteiJyotaisbtCdConstants.DATA_MAKING) {
                                    setteiVal = jyotaiSbtNm;
                                } else {
                                    setteiVal = toFormatKeisokuVal(2, kyokusei, setteiVal2);
                                }
                                //v2_2-28 変更終了

                                tempRowInfo.append(keisokuVal);
                                tempRowInfo.append(SPACE_HAN);
                                tempRowInfo.append(SLASH_ZEN);
                                tempRowInfo.append(SPACE_HAN);
                                tempRowInfo.append(setteiVal);
                            } else {
                                // SNMP以外の場合
                                // 数値(４．３)出力編集
                                String keisokuVal = toFormatKeisokuVal(1, kyokusei, setteiVal1);
                                //v2_2-28 変更開始
                                //String setteiVal = toFormatKeisokuVal(1, kyokusei, setteiVal2);
                                String setteiVal = null;
                                if (jyotaiSbtCd == SetteiJyotaisbtCdConstants.DATA_MAKING) {
                                    setteiVal = jyotaiSbtNm;
                                } else {
                                    setteiVal = toFormatKeisokuVal(1, kyokusei, setteiVal2);
                                }
                                //v2_2-28 変更終了

                                tempRowInfo.append(keisokuVal);
                                tempRowInfo.append(SPACE_HAN);
                                tempRowInfo.append(SLASH_ZEN);
                                tempRowInfo.append(SPACE_HAN);
                                tempRowInfo.append(setteiVal);
                            }
                        } else if (keisokutansisbtCd == KeisokuTansiSbtCdConstants.TIME) {
                            // 時間の計測値の場合
                            // 時間出力１編集
                            String keisokuVal = toFormatKeisokuVal(3, kyokusei, setteiVal1);
                            //v2_2-28 変更開始
                            //String setteiVal = toFormatKeisokuVal(3, kyokusei, setteiVal2);
                            String setteiVal = null;
                            if (jyotaiSbtCd == SetteiJyotaisbtCdConstants.DATA_MAKING) {
                                setteiVal = jyotaiSbtNm;
                            } else {
                                setteiVal = toFormatKeisokuVal(3, kyokusei, setteiVal2);
                            }
                            //v2_2-28 変更終了

                            tempRowInfo.append(keisokuVal);
                            tempRowInfo.append(SPACE_HAN);
                            tempRowInfo.append(SLASH_ZEN);
                            tempRowInfo.append(SPACE_HAN);
                            tempRowInfo.append(setteiVal);
                        }
                        tempRowInfo.append(SPACE_ZEN);
                        tempRowInfo.append(keisokutaniNm);
                    } else {
                        // 計測値エラーコードが正常以外の場合
                        tempRowInfo.append(keisokuErrNm);
                    }
                } else if (keihoSibtCd == KeihoSibtCdConstants.TIME_THRESHOLD) {
                    // 警報識別ＣＤが時間しきい値警報の場合
                    // 時間出力１編集
                    String keisokuVal = toFormatKeisokuVal(3, kyokusei, setteiVal1);
                    String setteiVal = toFormatKeisokuVal(3, kyokusei, setteiVal2);

                    tempRowInfo.append(keisokuVal);
                    tempRowInfo.append(SPACE_HAN);
                    tempRowInfo.append(SLASH_ZEN);
                    tempRowInfo.append(SPACE_HAN);
                    tempRowInfo.append(setteiVal);
                    tempRowInfo.append(SPACE_ZEN);
                    tempRowInfo.append(keisokutaniNm);
                }
                keihoInfoRow3.append(tempRowInfo.toString());

                // 警報情報３行目を挿入
                tableRow.setValueAt(keihoInfoRow3.toString(), 0);
                tableRow.setCellStyleAt(cellStyle, 0);
                tableRowGroup.addTableRow(tableRow);

                // 検出値/設定値(マップ用文字列)
                setteiValBf.append(tempRowInfo.toString());
                //v2_2-28 削除開始
                //setteiValBf.append(SPACE_HAN);
                //setteiValBf.append(keisokutaniNm);
                //v2_2-28 削除終了
            }
            /* △△△△ 警報情報３行目 △△△△ */

            //CWK2-0227PT2 修正開始
            //// テーブルに情報を追加
            //seigyoEquipExecuteTable.compareAdditionTableRowGroup(tableRowGroup);
            seigyoEquipExecuteTableList.add(tableRowGroup);
            //CWK2-0227PT2 修正終了
            // テーブル行数の加算
            tableRowCount += rowCount;

            if (i != (genDuringAlarmInfo.length - 1)) {
                // 最終行以外の場合
                // マッピング用文字列へ改行コードを追加
                khatuDtBf.append(CSV_NEWLINECODE);
                keihoSbtNmBf.append(CSV_NEWLINECODE);
                keihouNmBf.append(CSV_NEWLINECODE);
                taioubunruiNmBf.append(CSV_NEWLINECODE);
                commonAlarmValBf.append(CSV_NEWLINECODE);
                setteiValBf.append(CSV_NEWLINECODE);
            }
        }
        // テーブル行数の設定
        seigyoEquipExecuteTable.setTableRowCount(tableRowCount);

        // 遠隔制御装置実施情報マップの設定
        remoteCtrlEquipActMap.put(CSVMAPKEY_KHATUDT, khatuDtBf.toString()); // 警報発生日時
        remoteCtrlEquipActMap.put(CSVMAPKEY_KEIHOSBTNM, keihoSbtNmBf.toString()); // 警報種別
        remoteCtrlEquipActMap.put(CSVMAPKEY_KEIHOUNM, keihouNmBf.toString()); // 警報内容
        remoteCtrlEquipActMap.put(CSVMAPKEY_TAIOUBUNRUINM, taioubunruiNmBf.toString()); // 対応分類
        remoteCtrlEquipActMap.put(CSVMAPKEY_COMMONALARMVAL, commonAlarmValBf.toString()); // 共有フラグ
        remoteCtrlEquipActMap.put(CSVMAPKEY_SETTEIVAL, setteiValBf.toString()); // 検出値/設定値
    }


    /**
     * <p>[概 要] 計測情報の表示処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param replyScrInitInfoGetParam 画面初期情報取得応答パラメータ
     * @param regIntMeasResultInfo 定間隔計測値情報
     * @param seigyoEquipExecuteTable 遠隔制御装置実施テーブル
     * @param remoteCtrlEquipActMap 遠隔制御装置実施マップ
     * @param seigyoEquipExecuteTableList 遠隔制御装置実施リスト
     */
    static void regIntMeasResultInfoDisp(IReplyScrInitInfoGetParamBO replyScrInitInfoGetParam,
                    RegIntMeasResultInfo[] regIntMeasResultInfo,
                    SeigyoEquipExecuteMultiScrollTable seigyoEquipExecuteTable,
                    //CWK2-0227PT2 修正開始
                    //HashMap remoteCtrlEquipActMap) {
                    HashMap remoteCtrlEquipActMap,
                    List seigyoEquipExecuteTableList) {
                    //CWK2-0227PT2 修正終了

        StringBuffer keisokuNmBf = new StringBuffer(); // 計測値名称
        StringBuffer keisokuBf = new StringBuffer(); // 計測値

        BaseCellStyle cellStyle = null; // セルスタイル
        BaseTableRowGroup tableRowGroup = null; // 行グループ
        BaseTableRow tableRow = null; // 行

        int saisyutyuFlg = 0; // 「採取中」を2件以上表示しないためのフラグ

        for (int i = 0; i < regIntMeasResultInfo.length; i++) {

            // セルスタイルの取得
            if (i == 0 && i == (regIntMeasResultInfo.length - 1)) {
                // 先頭行 且つ 最終行(計測行が1行)の場合
                cellStyle = getCellStyle(true, true);
            } else if (i == 0 && i != (regIntMeasResultInfo.length - 1)) {
                // 先頭行の場合
                cellStyle = getCellStyle(true, false);
            } else if (i != 0 && i == (regIntMeasResultInfo.length - 1)) {
                // 最終行の場合
                cellStyle = getCellStyle(false, true);
            } else {
                // 上記以外の場合
                cellStyle = getCellStyle(false, false);
            }

            // 行グループを生成
            tableRowGroup = new BaseTableRowGroup(SEIGYOEQUIPEXECUTETABLE_COLUMN_SIZE, 1, 0);
            // 行を生成
            tableRow = new BaseTableRow(SEIGYOEQUIPEXECUTETABLE_COLUMN_SIZE);

            // 画面初期情報取得応答パラメータから設備I/F種別を取得
            int sotiIfCd = NullValueConstants.INT_NULL;
            BillEquipRelInfo billEquipRelInfo = replyScrInitInfoGetParam.getBillEquipRelInfo();
            if (billEquipRelInfo != null) {
                sotiIfCd = billEquipRelInfo.getSotiIfCdSoti();
            }
            int keisokuErrCd = regIntMeasResultInfo[i].getKeisokuErrCd();
            int keisokutansiSbtCd = regIntMeasResultInfo[i].getKeisokutansiSbtCd();
            String keisokuErrVal = regIntMeasResultInfo[i].getKeisokuErrVal();
            int keisokuCd = regIntMeasResultInfo[i].getKeisokuCd();
            String keisokuNm = regIntMeasResultInfo[i].getKeisokuNm();
            BigDecimal keisoku = regIntMeasResultInfo[i].getKeisoku();
            String keisokutaniNm = regIntMeasResultInfo[i].getKeisokutaniNm();
            //CWK2-0018SI4 修正開始
            //String kyokusei = "";
            String kyokusei = StringUtil.toEmptyString(regIntMeasResultInfo[i].getKyokusei());
            //CWK2-0018SI4 修正終了

            // 挿入文字列
            StringBuffer keisokuInfoRow = new StringBuffer();
            keisokuInfoRow.append(SPACE_ZEN);
            keisokuInfoRow.append(SPACE_ZEN);
            keisokuInfoRow.append(SPACE_ZEN);
            keisokuInfoRow.append(SPACE_ZEN);
            keisokuInfoRow.append(SPACE_HAN);
            if (keisokuErrCd == KeisokuErrCdConstants.NORMAL
                    || (keisokuErrCd == KeisokuErrCdConstants.COMMUNICATION_TROUBLE && keisoku != null)
                    || (keisokuErrCd == KeisokuErrCdConstants.REGULATION_DURING && keisoku != null)) {
                // 計測値エラーCDが正常(1)
                // 又は 通信異常(4)かつ計測値ありの場合
                // 又は 業務規制中(5)かつ計測値ありの場合

                keisokuNm = StringUtil.rightPadding(keisokuNm, SPACE_ZEN, 20);
                keisokuInfoRow.append(keisokuNm);
                keisokuInfoRow.append(SPACE_HAN);

                String keisokuVal = null;
                if (keisokutansiSbtCd == KeisokuTansiSbtCdConstants.GENERAL) {
                    // 計測端子種別CDが一般計測値(1)の場合

                    if (sotiIfCd != SotiIfCdConstants.SNMP) {
                        // 装置I/F種別がSNMPの場合
                        // 数値(４．３)出力編集
                        keisokuVal = toFormatKeisokuVal(1, kyokusei, keisoku);

                    } else {
                        // 装置I/F種別がSNMP以外の場合
                        // 数値(８桁)出力編集
                        keisokuVal = toFormatKeisokuVal(2, kyokusei, keisoku);
                    }
                } else if (keisokutansiSbtCd == KeisokuTansiSbtCdConstants.TIME) {
                    // 計測端子種別CDが時間計測値(2)の場合
                    // CWK2-0119 FC 修正開始
//                  // 時間出力２編集
//                  keisokuVal = toFormatKeisokuVal(4, kyokusei, keisoku);
                    // 時間出力１編集
                    keisokuVal = toFormatKeisokuVal(3, kyokusei, keisoku);
                    // CWK2-0119 FC 修正終了
                }
                keisokuVal = StringUtil.leftPadding(keisokuVal, SPACE_HAN, 9);
                keisokuInfoRow.append(keisokuVal);
                keisokuInfoRow.append(SPACE_ZEN);
                keisokuInfoRow.append(keisokutaniNm);

                // 計測値名称(マップ用文字列)
                keisokuNmBf.append(StringUtil.rtrim(keisokuNm));
                // 計測値(マップ用文字列)
                keisokuBf.append(StringUtil.ltrim(keisokuVal));
                keisokuBf.append(SPACE_HAN);
                keisokuBf.append(keisokutaniNm);
            } else if (keisokuErrCd == KeisokuErrCdConstants.INITIAL_VALUE) {
                // 計測値エラーCDが未取得(0)の場合

                // フラグを使用し、2件以上表示させない
                if (saisyutyuFlg == 0) {
                    keisokuErrVal = StringUtil.rightPadding(keisokuErrVal, SPACE_ZEN, 20);
                    keisokuInfoRow.append(keisokuErrVal);

                    // 計測値名称(マップ用文字列)
                    keisokuNmBf.append(StringUtil.rtrim(keisokuErrVal));
                    saisyutyuFlg = 1;
                } else {
                    continue;
                }

            } else if ((keisokuErrCd == KeisokuErrCdConstants.COMMUNICATION_TROUBLE
                    && keisokuCd != NullValueConstants.INT_NULL)
                    || (keisokuErrCd == KeisokuErrCdConstants.REGULATION_DURING)) {
                // 通信異常(4) かつ 計測内容CD≠NULL で計測値なし
                // 又は 業務規制中(5) で計測値なしの場合
                keisokuNm = StringUtil.rightPadding(keisokuNm, SPACE_ZEN, 20);
                keisokuInfoRow.append(keisokuNm);
                keisokuInfoRow.append(SPACE_HAN);
                String keisokuVal = StringUtil.leftPadding(HYPHEN_ZEN, SPACE_HAN, 9);
                keisokuInfoRow.append(keisokuVal);
                keisokuInfoRow.append(SPACE_ZEN);
                keisokuInfoRow.append(keisokutaniNm);

                // 計測値名称(マップ用文字列)
                keisokuNmBf.append(StringUtil.rtrim(keisokuNm));
                // 計測値(マップ用文字列)
                keisokuBf.append(StringUtil.ltrim(keisokuVal));
                keisokuBf.append(SPACE_HAN);
                keisokuBf.append(keisokutaniNm);

            } else if (keisokuErrCd == KeisokuErrCdConstants.COMMUNICATION_TROUBLE) {
                // 通信異常(4) かつ 計測内容CD=NULL で計測値なしの場合
                // 表示しない
                continue;
            } else {
                // 上記以外の場合 計測不能(2) 又は 計測値異常(3)の場合

                keisokuNm = StringUtil.rightPadding(keisokuNm, SPACE_ZEN, 20);
                keisokuInfoRow.append(keisokuNm);
                keisokuInfoRow.append(SPACE_HAN);
                keisokuInfoRow.append(keisokuErrVal);

                // 計測値名称(マップ用文字列)
                keisokuNmBf.append(StringUtil.rtrim(keisokuNm));
                // 計測値(マップ用文字列)
                keisokuBf.append(StringUtil.rtrim(keisokuErrVal));
            }
            // 計測情報行を挿入
            tableRow.setValueAt(keisokuInfoRow.toString(), 0);
            tableRow.setCellStyleAt(cellStyle, 0);
            tableRowGroup.addTableRow(tableRow);
            //CWK2-0227PT2 修正開始
            //seigyoEquipExecuteTable.compareAdditionTableRowGroup(tableRowGroup);
            seigyoEquipExecuteTableList.add(tableRowGroup);
            //CWK2-0227PT2 修正終了

            if (i != (regIntMeasResultInfo.length - 1)) {
                // 最終行以外の場合
                // マッピング用文字列へ改行コードを追加
                keisokuNmBf.append(CSV_NEWLINECODE);
                keisokuBf.append(CSV_NEWLINECODE);
            }
        }
        // テーブル行数の設定
        seigyoEquipExecuteTable.setTableRowCount(regIntMeasResultInfo.length);

        // 遠隔制御装置実施情報マップの設定
        remoteCtrlEquipActMap.put(CSVMAPKEY_KEISOKUNM, keisokuNmBf.toString()); // 計測値名称
        remoteCtrlEquipActMap.put(CSVMAPKEY_KEISOKU, keisokuBf.toString()); // 計測値
    }


    /**
     * <p>[概 要] 要求制限エラーメッセージの表示処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0012SP対応により追加。</p>
     * @param requestLimitErrorNaiyo 要求制限エラー内容
     * @param seigyoEquipExecuteTable 遠隔制御装置実施テーブル
     * @param remoteCtrlEquipActMap 遠隔制御装置実施マップ
     * @param seigyoEquipExecuteTableList 遠隔制御装置実施リスト
     */
    static void requestLimitErrorMessageDisp(String requestLimitErrorNaiyo,
                    SeigyoEquipExecuteMultiScrollTable seigyoEquipExecuteTable,
                   //CWK2-0227PT2 修正開始
                   //HashMap remoteCtrlEquipActMap) {
                   HashMap remoteCtrlEquipActMap,
                   List seigyoEquipExecuteTableList) {
                   //CWK2-0227PT2 修正終了
        // 行グループを生成
        BaseTableRowGroup tableRowGroup = new BaseTableRowGroup(SEIGYOEQUIPEXECUTETABLE_COLUMN_SIZE, 1, 0);
        // 行を生成
        BaseTableRow tableRow = new BaseTableRow(SEIGYOEQUIPEXECUTETABLE_COLUMN_SIZE);
        // セルスタイルを生成
        BaseCellStyle cellStyle = getCellStyle(true, true);

        // エラーメッセージの設定
        tableRow.setValueAt(SPACE_ZEN
                + SPACE_ZEN
                + SPACE_ZEN
                + SPACE_ZEN
                + SPACE_HAN
                + requestLimitErrorNaiyo, 0);
        tableRow.setCellStyleAt(cellStyle, 0);
        tableRowGroup.addTableRow(tableRow);
        //CWK2-0227PT2 修正開始
        //seigyoEquipExecuteTable.compareAdditionTableRowGroup(tableRowGroup);
        seigyoEquipExecuteTableList.add(tableRowGroup);
        //CWK2-0227PT2 修正終了

        // テーブル行数の設定
        seigyoEquipExecuteTable.setTableRowCount(1);

        // 遠隔制御装置実施情報マップの設定
        remoteCtrlEquipActMap.put(CSVMAPKEY_KEISOKUNM, requestLimitErrorNaiyo);
    }


    /**
     * <p>[概 要] 定間隔計測情報取得中のエラー表示です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message エラーメッセージ
     * @param seigyoEquipExecuteTable 遠隔制御装置実施テーブル
     * @param seigyoEquipExecuteTableList 遠隔制御装置実施リスト
     */
    static void regIntMeasInfoErrDisp(String message,
                    //CWK2-0227PT2 修正開始
                    //SeigyoEquipExecuteMultiScrollTable seigyoEquipExecuteTable) {
                    SeigyoEquipExecuteMultiScrollTable seigyoEquipExecuteTable,
                    List seigyoEquipExecuteTableList) {
                    //CWK2-0227PT2 修正終了

        // 行グループを生成
        BaseTableRowGroup tableRowGroup = new BaseTableRowGroup(SEIGYOEQUIPEXECUTETABLE_COLUMN_SIZE, 1, 0);
        // 行を生成
        BaseTableRow tableRow = new BaseTableRow(SEIGYOEQUIPEXECUTETABLE_COLUMN_SIZE);
        // セルスタイルを生成
        BaseCellStyle cellStyle = getCellStyle(true, true);

        // エラーメッセージの設定
        tableRow.setValueAt(message, 0);
        tableRow.setCellStyleAt(cellStyle, 0);
        tableRowGroup.addTableRow(tableRow);
        //CWK2-0227PT2 修正開始
        //seigyoEquipExecuteTable.compareAdditionTableRowGroup(tableRowGroup);
        seigyoEquipExecuteTableList.add(tableRowGroup);
        seigyoEquipExecuteTable.addTableRowGroups(seigyoEquipExecuteTableList);
        //CWK2-0227PT2 修正終了

        // テーブル行数の設定
        seigyoEquipExecuteTable.setTableRowCount(1);
    }


    /**
     * <p>[概 要] 警報種別の文字色を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keihousbtCd 警報種別ＣＤ
     * @return 文字色
     */
    static Color getKeihousbtCharClolor(int keihousbtCd) {

        if (keihousbtCd == KeihouSbtCdConstants.SMJ) {

            return ScreenColorConstants.CHAR_SMJ;
        } else if (keihousbtCd == KeihouSbtCdConstants.MJ) {

            return ScreenColorConstants.CHAR_MJ;
        } else if (keihousbtCd == KeihouSbtCdConstants.COMM_TROUBLE) {

            return ScreenColorConstants.CHAR_COMM_TRBL;
        } else if (keihousbtCd == KeihouSbtCdConstants.POWER_FAILURE) {

            return ScreenColorConstants.CHAR_POWERFAIL;
        } else if (keihousbtCd == KeihouSbtCdConstants.MN) {

            return ScreenColorConstants.CHAR_MN;
        } else if (keihousbtCd == KeihouSbtCdConstants.ST) {

            return ScreenColorConstants.CHAR_ST;
        } else if (keihousbtCd == KeihouSbtCdConstants.DT) {

            return ScreenColorConstants.CHAR_DT;
        } else if (keihousbtCd == KeihouSbtCdConstants.DI) {

            return ScreenColorConstants.CHAR_DI;
        } else if (keihousbtCd == KeihouSbtCdConstants.US) {

            return ScreenColorConstants.CHAR_US;
        } else if (keihousbtCd == KeihouSbtCdConstants.OTHERS) {

            return ScreenColorConstants.CHAR_OTHER;
        } else {

            return BaseColorConstants.FORE_WIDGETS;
        }
    }


    /**
     * <p>[概 要] 警報種別の背景色を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keihousbtCd 警報種別ＣＤ
     * @return 背景色
     */
    static Color getKeihousbtBackClolor(int keihousbtCd) {

        if (keihousbtCd == KeihouSbtCdConstants.SMJ) {

            return ScreenColorConstants.BACK_SMJ;
        } else if (keihousbtCd == KeihouSbtCdConstants.MJ) {

            return ScreenColorConstants.BACK_MJ;
        } else if (keihousbtCd == KeihouSbtCdConstants.COMM_TROUBLE) {

            return ScreenColorConstants.BACK_COMM_TRBL;
        } else if (keihousbtCd == KeihouSbtCdConstants.POWER_FAILURE) {

            return ScreenColorConstants.BACK_POWERFAIL;
        } else if (keihousbtCd == KeihouSbtCdConstants.MN) {

            return ScreenColorConstants.BACK_MN;
        } else if (keihousbtCd == KeihouSbtCdConstants.ST) {

            return ScreenColorConstants.BACK_ST;
        } else if (keihousbtCd == KeihouSbtCdConstants.DT) {

            return ScreenColorConstants.BACK_DT;
        } else if (keihousbtCd == KeihouSbtCdConstants.DI) {

            return ScreenColorConstants.BACK_DI;
        } else if (keihousbtCd == KeihouSbtCdConstants.US) {

            return ScreenColorConstants.BACK_US;
        } else if (keihousbtCd == KeihouSbtCdConstants.OTHERS) {

            return ScreenColorConstants.BACK_OTHER;
        } else {

            return BaseColorConstants.BACK_TABLE_CELL;
        }
    }


    /**
     * <p>[概 要] 警報日時をフォーマットします。</p>
     * <p>[詳 細] 警報日時の月、日、時の前ゼロを半角スペースに変換します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/31 v2_2-15 変更</p>
     * @param keihoDate 警報日時(フォーマット前)
     * @return 警報日時(フォーマット後)
     */
    static String toFormatKeihoDate(String keihoDate) {

        if (keihoDate == null) {
            return null;
        }

        int length = keihoDate.length();
        
        if (length == 19 || length == 16) {
            // 'YYYY/MM/DD HH:mm:ss'、または 'YYYY/MM/DD HH:mm' 形式の場合、月、日、時の前ゼロは半角スペースに変換
            char[] chrKeihoDate = keihoDate.toCharArray();
            if (chrKeihoDate[5] == CHAR_ZERO) {
                chrKeihoDate[5] = CHAR_SPACE_HAN;
            }
            if (chrKeihoDate[8] == CHAR_ZERO) {
                chrKeihoDate[8] = CHAR_SPACE_HAN;
            }
            if (chrKeihoDate[11] == CHAR_ZERO) {
                chrKeihoDate[11] = CHAR_SPACE_HAN;
            }
            return new String(chrKeihoDate);
        } else {
            return keihoDate;
        }
    }


    /**
     * <p>[概 要] セルスタイルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param topUmFlg トップボーダー有無フラグ
     * @param bottomUmFlg ボトムボーダー有無フラグ
     * @return セルスタイル
     */
    static BaseCellStyle getCellStyle(boolean topUmFlg, boolean bottomUmFlg) {

        // 通常セルボーダーサイドの設定
        // IV-V1-2-1 変更開始
        //final int cellBorderSide = JCTableEnum.BORDERSIDE_TOP
        //                           | JCTableEnum.BORDERSIDE_LEFT
        //                           | JCTableEnum.BORDERSIDE_RIGHT
        //                           | JCTableEnum.BORDERSIDE_BOTTOM;
        final MyBevelBorder cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, true, true, true);
        // IV-V1-2-1 変更終了

        // トップ無しセルボーダーサイドの設定
        // IV-V1-2-1 変更開始
        //final int noTopCellBorderSide = JCTableEnum.BORDERSIDE_LEFT
        //                           | JCTableEnum.BORDERSIDE_RIGHT
        //                           | JCTableEnum.BORDERSIDE_BOTTOM;
        final MyBevelBorder noTopCellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, true, true);
        // IV-V1-2-1 変更終了

        // ボトム無しセルボーダーサイドの設定
        // IV-V1-2-1 変更開始
        //final int noBottomCellBorderSide = JCTableEnum.BORDERSIDE_TOP
        //                             | JCTableEnum.BORDERSIDE_LEFT
        //                             | JCTableEnum.BORDERSIDE_RIGHT;
        final MyBevelBorder noBottomCellBorder = new MyBevelBorder(BevelBorder.RAISED, true, true, false, true);
        // IV-V1-2-1 変更終了

        // トップ無し&ボトム無しセルボーダーサイドの設定
        // IV-V1-2-1 変更開始
        //final int noTopNoBottomCellBorderSide = JCTableEnum.BORDERSIDE_LEFT
        //                             | JCTableEnum.BORDERSIDE_RIGHT;
        final MyBevelBorder noTopNoBottomCellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, false, true);
        // IV-V1-2-1 変更終了


        // セルスタイルを生成
        BaseCellStyle cellStyle = new BaseCellStyle();
        // セルスタイルにセルの水平位置を設定
        cellStyle.setHorizontalAlignment(JLabel.LEFT);
        // セルスタイルにセルの垂直位置を設定
        cellStyle.setVerticalAlignment(JLabel.CENTER);
        // セルスタイルに編集不可を設定
        cellStyle.setEditable(false);
        // 条件によりセルボーダサイドを設定
        if (topUmFlg && bottomUmFlg) {
            // IV-V1-2-1 変更開始
            //cellStyle.setCellBorderSides(cellBorderSide);
            cellStyle.setBorder(cellBorder);
        } else if (!topUmFlg && bottomUmFlg) {
            //cellStyle.setCellBorderSides(noTopCellBorderSide);
            cellStyle.setBorder(noTopCellBorder);
        } else if (topUmFlg && !bottomUmFlg) {
            //cellStyle.setCellBorderSides(noBottomCellBorderSide);
            cellStyle.setBorder(noBottomCellBorder);
        } else {
            //cellStyle.setCellBorderSides(noTopNoBottomCellBorderSide);
            cellStyle.setBorder(noTopNoBottomCellBorder);
            // IV-V1-2-1 変更終了
        }

        return cellStyle;
    }
}

/*
 * $Log: RegIntMeasInfoDisp.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
