import ms from 'ms';
import type { CreditData, DevData } from '../types/application.ts';
import type { EmbedStyleData } from '../types/discord.ts';

export const TicketInactivityCloseDelay = ms('7d');
export const TicketInactivityCloseWarning = "If we're waiting on a reply from you, this ticket will be closed";

export const EmbedStyles = {
  Generic: { color: 'Blue' },
  Warning: { author: { name: 'An Warning has occurred' }, color: 'Yellow' },
  Error: { author: { name: 'An Error has occurred' }, color: 'Red' },
  Success: { author: { name: 'Success' }, color: 'Green' },
  DataInfo: {
    title: 'Showing Data',
    color: 'Pink',
    footer: 'Amber',
    footerMessage: 'Embed Last Updated',
    timestamp: 'Now'
  }
} satisfies Record<string, EmbedStyleData>;

export const CommonDevs = {
  Maintainer: {
    displayName: 'Maintainer',
    githubUsername: '',
    type: 'Maintainer',
    avatarURL: '',
    discord: { username: '', id: '' },
    note: ''
  },
  Contributor: {
    displayName: 'Contributor',
    githubUsername: '',
    type: 'Contributor'
  }
} satisfies Record<string, DevData>;

export const MiscCredits: CreditData[] = [];

export function parseMiscCredit({ name, description, link }: CreditData): string {
  return `- **[${name}](<https://${link}>):** ${description}`;
}

export function parseMiscCredits(credits: CreditData[]): string[] {
  return credits.map((line) => parseMiscCredit(line));
}

export function getParsedMiscCredits(): string[] {
  return parseMiscCredits(MiscCredits);
}
